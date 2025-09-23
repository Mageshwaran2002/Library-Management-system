package com.example.library.repository;

import com.example.library.entity.Borrowing;
import com.example.library.entity.Member;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BorrowingRepository extends JpaRepository<Borrowing, Long> {
    Boolean existsByBook_IdAndMember_IdAndStatus(Long bookId, Long memberId, String status);

    @Query("SELECT b.member from Borrowing b WHERE b.book.title = :title")
    List<Member> findMembersByBookTitle(@Param("title") String title);
}
