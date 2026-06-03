package com.library.controller;

import com.library.model.IssueRecord;
import com.library.model.Member;
import com.library.service.MemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/members")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    // POST /members — Register a new member
    @PostMapping
    public ResponseEntity<Member> registerMember(@Valid @RequestBody Member member) {
        return ResponseEntity.status(HttpStatus.CREATED).body(memberService.registerMember(member));
    }

    // GET /members — View all members
    @GetMapping
    public ResponseEntity<List<Member>> getAllMembers() {
        return ResponseEntity.ok(memberService.getAllMembers());
    }

    // GET /members/{id} — View member details
    @GetMapping("/{id}")
    public ResponseEntity<Member> getMemberById(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getMemberById(id));
    }

    // GET /members/{id}/issued-books — Books currently issued to a member
    @GetMapping("/{id}/issued-books")
    public ResponseEntity<List<IssueRecord>> getIssuedBooks(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getIssuedBooks(id));
    }

    // GET /members/{id}/history — Full issue history for a member
    @GetMapping("/{id}/history")
    public ResponseEntity<List<IssueRecord>> getIssueHistory(@PathVariable Long id) {
        return ResponseEntity.ok(memberService.getIssueHistory(id));
    }
}
