package com.example.library.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateBookDTO {
    @NotBlank(message = "Title must not be empty or null.")
    @Schema(description = "Book title", example = "title of the book")
    private String title;

    @Schema(description = "ID of the author who wrote the book", example = "1")
    private Long authorId;

    @Size(min = 13, max = 13, message = "ISBN must be 13 digits.")
    @Schema(description = "ISBN number of the book", example = "1234567890987")
    private String isbn;
}
