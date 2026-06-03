package com.library.service;

import com.library.exception.BusinessException;
import com.library.exception.ResourceNotFoundException;
import com.library.model.IssueRecord;
import com.library.model.Member;
import com.library.repository.IssueRecordRepository;
import com.library.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;
    private final IssueRecordRepository issueRecordRepository;

    // ── Register Member ────────────────────────────────────────────────────────
    public Member registerMember(Member member) {
        memberRepository.findByEmail(member.getEmail()).ifPresent(m -> {
            throw new BusinessException("Email already registered: " + member.getEmail());
        });
        return memberRepository.save(member);
    }

    // ── Get All Members ────────────────────────────────────────────────────────
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // ── Get Member By ID ───────────────────────────────────────────────────────
    public Member getMemberById(Long id) {
        return memberRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Member not found with ID: " + id));
    }

    // ── Books Issued to a Member ───────────────────────────────────────────────
    public List<IssueRecord> getIssuedBooks(Long memberId) {
        Member member = getMemberById(memberId);
        return issueRecordRepository.findByMemberAndReturnedFalse(member);
    }

    // ── Full Issue History for a Member ───────────────────────────────────────
    public List<IssueRecord> getIssueHistory(Long memberId) {
        Member member = getMemberById(memberId);
        return issueRecordRepository.findByMember(member);
    }
}
