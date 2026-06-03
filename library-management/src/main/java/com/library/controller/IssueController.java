package com.library.controller;

import com.library.dto.IssueRequest;
import com.library.model.IssueRecord;
import com.library.service.IssueService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/issues")
@RequiredArgsConstructor
public class IssueController {

    private final IssueService issueService;

    // POST /issues/issue — Issue a book to a member
    @PostMapping("/issue")
    public ResponseEntity<IssueRecord> issueBook(@Valid @RequestBody IssueRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(issueService.issueBook(request));
    }

    // PUT /issues/return/{issueId} — Return an issued book
    @PutMapping("/return/{issueId}")
    public ResponseEntity<IssueRecord> returnBook(@PathVariable Long issueId) {
        return ResponseEntity.ok(issueService.returnBook(issueId));
    }

    // GET /issues — View all issue records
    @GetMapping
    public ResponseEntity<List<IssueRecord>> getAllIssues() {
        return ResponseEntity.ok(issueService.getAllIssues());
    }

    // GET /issues/{issueId} — View a specific issue record
    @GetMapping("/{issueId}")
    public ResponseEntity<IssueRecord> getIssueById(@PathVariable Long issueId) {
        return ResponseEntity.ok(issueService.getIssueById(issueId));
    }
}
