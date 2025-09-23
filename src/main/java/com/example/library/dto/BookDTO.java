package com.example.library.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Book data transfer object returned by APIs")
public class BookDTO {
    @Schema(description = "Book id", example = "1")
    private Long id;

    @Schema(description = "Book title", example = "Title of the book")
    private String title;

    @Schema(description = "Author name", example = "Rohith H")
    private String authorName;

    @Schema(description = "ISBN number", example = "1234567890987")
    private String isbn;

    @Schema(hidden = true)
    private List<BorrowingInfoDTO> borrowings = new ArrayList<>();
}
