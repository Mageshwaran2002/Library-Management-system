package com.example.library.service;

import com.example.library.dto.BorrowingDTO;
import com.example.library.dto.CreateBorrowingDTO;
import com.example.library.dto.MemberDTO;
import com.example.library.dto.UpdateBorrowingDTO;
import com.example.library.entity.Member;

import java.util.List;

public interface BorrowingService {
    List<BorrowingDTO> getBorrowings();
    List<MemberDTO> getMembersByBook(String title);
    BorrowingDTO getBorrowingById(Long id);
    BorrowingDTO createBorrowing(CreateBorrowingDTO createBorrowingDTO);
    BorrowingDTO updateBorrowing(UpdateBorrowingDTO updateBorrowingDTO, Long id);
    void deleteBorrowing(Long id);
}
