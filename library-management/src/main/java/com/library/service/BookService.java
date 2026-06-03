package com.library.service;

import com.library.exception.ResourceNotFoundException;
import com.library.model.Book;
import com.library.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {

    private final BookRepository bookRepository;

    // ── Add Book ───────────────────────────────────────────────────────────────
    public Book addBook(Book book) {
        book.setAvailable(true);
        return bookRepository.save(book);
    }

    // ── Get All Books ──────────────────────────────────────────────────────────
    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    // ── Get Available Books ────────────────────────────────────────────────────
    public List<Book> getAvailableBooks() {
        return bookRepository.findByAvailableTrue();
    }

    // ── Search Books ───────────────────────────────────────────────────────────
    public List<Book> searchBooks(String keyword) {
        return bookRepository.findByTitleContainingIgnoreCaseOrAuthorContainingIgnoreCase(keyword, keyword);
    }

    // ── Get Book By ID ─────────────────────────────────────────────────────────
    public Book getBookById(Long id) {
        return bookRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found with ID: " + id));
    }

    // ── Save Book (used internally) ────────────────────────────────────────────
    public Book save(Book book) {
        return bookRepository.save(book);
    }
}
