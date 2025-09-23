package com.example.library.controller;

import com.example.library.dto.BorrowingDTO;
import com.example.library.dto.CreateBorrowingDTO;
import com.example.library.dto.MemberDTO;
import com.example.library.dto.UpdateBorrowingDTO;
import com.example.library.service.BorrowingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/borrowings")
public class BorrowingController {
    @Autowired
    private BorrowingService borrowingService;

    @GetMapping
    public List<BorrowingDTO> borrowingDTOS() {
        return borrowingService.getBorrowings();
    }

    @GetMapping("/{id}")
    public BorrowingDTO getBorrowingById(@PathVariable Long id) {
        return borrowingService.getBorrowingById(id);
    }

    @GetMapping("/book-title")
    public List<MemberDTO> getMembersByborrowing(@RequestParam String title) {
        return borrowingService.getMembersByBook(title);
    }

    @PostMapping
    public ResponseEntity<BorrowingDTO> createBorrowing(@Valid @RequestBody CreateBorrowingDTO createBorrowingDTO) {
        BorrowingDTO dto = borrowingService.createBorrowing(createBorrowingDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public BorrowingDTO updateBorrowing(@PathVariable Long id,
                                        @RequestBody UpdateBorrowingDTO updateBorrowingDTO) {
        return borrowingService.updateBorrowing(updateBorrowingDTO, id);
    }

    @DeleteMapping("/{id}")
    public void deleteBorrowing(@PathVariable Long id) {
        borrowingService.deleteBorrowing(id);
    }
}
