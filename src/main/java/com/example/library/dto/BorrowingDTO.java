package com.example.library.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowingDTO {
    private Long id;
    private Long book_id;
    private String title;
    private Long member_id;
    private String memberName;
    private LocalDate borrowedDate;
    private LocalDate returnedDate;
    private String status;
}
