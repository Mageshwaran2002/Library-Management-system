package com.example.library.mapper;

import com.example.library.dto.BorrowingDTO;
import com.example.library.dto.CreateBorrowingDTO;
import com.example.library.dto.UpdateBorrowingDTO;
import com.example.library.entity.Book;
import com.example.library.entity.Borrowing;
import com.example.library.entity.Member;
import org.springframework.stereotype.Component;

@Component
public class BorrowingMapper {
    public static BorrowingDTO response(Borrowing borrowing) {
        if (borrowing == null) return null;
        BorrowingDTO borrowingDTO = new BorrowingDTO();
        borrowingDTO.setId(borrowing.getId());
        borrowingDTO.setBook_id(borrowing.getBook().getId());
        borrowingDTO.setTitle(borrowing.getBook().getTitle());
        borrowingDTO.setMember_id(borrowing.getMember().getId());
        borrowingDTO.setMemberName(borrowing.getMember().getName());
        borrowingDTO.setBorrowedDate(borrowing.getBorrowedDate());
        borrowingDTO.setReturnedDate(borrowing.getReturnedDate());
        borrowingDTO.setStatus(borrowing.getStatus());

        return borrowingDTO;
    }

    public static Borrowing toEntity(CreateBorrowingDTO createBorrowingDTO, Book book, Member member) {
        if (createBorrowingDTO == null) return null;

        Borrowing borrowing = new Borrowing();
        borrowing.setBorrowedDate(createBorrowingDTO.getBorrowedDate());
        borrowing.setStatus(createBorrowingDTO.getStatus());
        borrowing.setBook(book);
        borrowing.setMember(member);

        return borrowing;
    }

    public static void updateExisting(UpdateBorrowingDTO updateBorrowingDTO, Borrowing existing) {
        if (updateBorrowingDTO == null) return;

        existing.setReturnedDate(updateBorrowingDTO.getReturnedDate());
        existing.setStatus(updateBorrowingDTO.getStatus());
    }

}
