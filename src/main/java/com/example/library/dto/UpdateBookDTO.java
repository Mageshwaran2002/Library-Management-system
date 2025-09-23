package com.example.library.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdateBookDTO {
    @Schema(description = "Title of the book", example = "Book's title.")
    private String title;

    @Schema(description = "ID of the author who wrote the book", example = "1")
    private Long authorId;

    @Schema(description = "ISBN number of the book", example = "1234567890987")
    private String isbn;
}
