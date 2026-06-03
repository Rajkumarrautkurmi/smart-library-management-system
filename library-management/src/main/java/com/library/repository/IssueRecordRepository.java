package com.library.repository;

import com.library.model.IssueRecord;
import com.library.model.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long> {

    // Count active (not returned) issues for a member
    long countByMemberAndReturnedFalse(Member member);

    // Get all active issues for a member
    List<IssueRecord> findByMemberAndReturnedFalse(Member member);

    // Get all issues (active + returned) for a member
    List<IssueRecord> findByMember(Member member);

    // Check if book is currently issued
    boolean existsByBookBookIdAndReturnedFalse(Long bookId);
}
