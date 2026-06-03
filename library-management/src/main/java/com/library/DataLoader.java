package com.library;

import com.library.dto.IssueRequest;
import com.library.model.Book;
import com.library.model.Member;
import com.library.service.BookService;
import com.library.service.IssueService;
import com.library.service.MemberService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
@Slf4j
public class DataLoader implements CommandLineRunner {

    private final BookService bookService;
    private final MemberService memberService;
    private final IssueService issueService;

    @Override
    public void run(String... args) {
        log.info("====== Loading Sample Data ======");

        // ── Books ──────────────────────────────────────────────────────────────
        Book b1 = bookService.addBook(Book.builder().title("Clean Code").author("Robert C. Martin").build());
        Book b2 = bookService.addBook(Book.builder().title("The Pragmatic Programmer").author("Andrew Hunt").build());
        Book b3 = bookService.addBook(Book.builder().title("Design Patterns").author("Gang of Four").build());
        Book b4 = bookService.addBook(Book.builder().title("Effective Java").author("Joshua Bloch").build());
        Book b5 = bookService.addBook(Book.builder().title("Spring in Action").author("Craig Walls").build());

        // ── Members ────────────────────────────────────────────────────────────
        Member m1 = memberService.registerMember(Member.builder().name("Alice Kumar").email("alice@college.edu").build());
        Member m2 = memberService.registerMember(Member.builder().name("Bob Sharma").email("bob@college.edu").build());
        Member m3 = memberService.registerMember(Member.builder().name("Carol Singh").email("carol@college.edu").build());

        // ── Sample Issues ──────────────────────────────────────────────────────
        IssueRequest r1 = new IssueRequest();
        r1.setBookId(b1.getBookId());
        r1.setMemberId(m1.getMemberId());
        issueService.issueBook(r1);

        IssueRequest r2 = new IssueRequest();
        r2.setBookId(b2.getBookId());
        r2.setMemberId(m1.getMemberId());
        issueService.issueBook(r2);

        IssueRequest r3 = new IssueRequest();
        r3.setBookId(b3.getBookId());
        r3.setMemberId(m2.getMemberId());
        issueService.issueBook(r3);

        log.info("====== Sample Data Loaded Successfully ======");
        log.info("Books: {}, Members: {}, Issues: 3", 5, 3);
        log.info("H2 Console: http://localhost:8080/h2-console");
        log.info("JDBC URL: jdbc:h2:mem:librarydb");
    }
}
