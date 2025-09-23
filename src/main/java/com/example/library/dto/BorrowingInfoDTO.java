package com.example.library.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BorrowingInfoDTO {
    @Schema(description = "Book ID as a string", example = "1")
    private String bookId;

    @Schema(description = "Borrowing details", example = "Borrowed:2025-09-01, Returned:2025-09-10, Status:RETURNED")
    private String info;
}
