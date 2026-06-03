package com.library.service;

import com.library.dto.IssueRequest;
import com.library.exception.BusinessException;
import com.library.exception.ResourceNotFoundException;
import com.library.model.Book;
import com.library.model.IssueRecord;
import com.library.model.Member;
import com.library.repository.IssueRecordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class IssueService {

    private static final int MAX_BOOKS_PER_MEMBER = 3;

    private final IssueRecordRepository issueRecordRepository;
    private final BookService bookService;
    private final MemberService memberService;

    // ── Issue a Book ───────────────────────────────────────────────────────────
    @Transactional
    public IssueRecord issueBook(IssueRequest request) {

        Book book = bookService.getBookById(request.getBookId());
        Member member = memberService.getMemberById(request.getMemberId());

        // Rule 1: Book must be available
        if (!book.isAvailable()) {
            throw new BusinessException(
                    "Book '" + book.getTitle() + "' is currently not available for issue.");
        }

        // Rule 2: Member cannot have more than 3 active issues
        long activeIssues = issueRecordRepository.countByMemberAndReturnedFalse(member);
        if (activeIssues >= MAX_BOOKS_PER_MEMBER) {
            throw new BusinessException(
                    "Member '" + member.getName() + "' has already reached the maximum limit of "
                            + MAX_BOOKS_PER_MEMBER + " issued books.");
        }

        // Mark book as unavailable
        book.setAvailable(false);
        bookService.save(book);

        // Create issue record
        IssueRecord record = IssueRecord.builder()
                .book(book)
                .member(member)
                .issueDate(LocalDate.now())
                .returned(false)
                .build();

        return issueRecordRepository.save(record);
    }

    // ── Return a Book ──────────────────────────────────────────────────────────
    @Transactional
    public IssueRecord returnBook(Long issueId) {

        IssueRecord record = issueRecordRepository.findById(issueId)
                .orElseThrow(() -> new ResourceNotFoundException("Issue record not found with ID: " + issueId));

        if (record.isReturned()) {
            throw new BusinessException("Book has already been returned for issue ID: " + issueId);
        }

        // Update record
        record.setReturned(true);
        record.setReturnDate(LocalDate.now());

        // Mark book as available again
        Book book = record.getBook();
        book.setAvailable(true);
        bookService.save(book);

        return issueRecordRepository.save(record);
    }

    // ── Get All Issue Records ──────────────────────────────────────────────────
    public List<IssueRecord> getAllIssues() {
        return issueRecordRepository.findAll();
    }

    // ── Get Issue By ID ────────────────────────────────────────────────────────
    public IssueRecord getIssueById(Long issueId) {
        return issueRecordRepository.findById(issueId)
                .orElseThrow(() -> new ResourceNotFoundException("Issue record not found with ID: " + issueId));
    }
}
