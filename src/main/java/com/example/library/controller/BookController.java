package com.example.library.controller;

import com.example.library.dto.BookDTO;
import com.example.library.dto.BooksPageResponse;
import com.example.library.dto.CreateBookDTO;
import com.example.library.dto.UpdateBookDTO;
import com.example.library.service.BookService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "Book management APIs")
public class BookController {

    @Autowired
    private BookService bookService;


    @GetMapping
    @Operation(
            summary = "Get paginated list of books",
            description = "Returns books with pagination and sorting",
            responses = {
                    @ApiResponse(responseCode = "200", description = "Books retrieved successfully")
            }
    )
    public ResponseEntity<BooksPageResponse> getAllBooks(
            @PageableDefault(page = 0, size = 5, sort = "title", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        Page<BookDTO> page = bookService.getAllBooks(pageable);

        BooksPageResponse response = new BooksPageResponse(
                page.getContent(),
                page.getTotalElements(),
                page.getTotalPages(),
                page.getNumber(),
                page.getSize(),
                page.isFirst(),
                page.isLast(),
                page.getNumberOfElements()
        );

        return ResponseEntity.ok(response);
    }

    @GetMapping("/by-author")
    @Operation(
            summary = "Get book by author name",
            description = "Fetch books by using author's name.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book found",
                            content = @Content(schema = @Schema(implementation = BookDTO.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Book not found")
            }
    )
    public List<BookDTO> getBooksByAuthor(@RequestParam String author) {
        return bookService.getBooksByAuthor(author);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get book by ID",
            description = "Fetch a book by its ID.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book found",
                            content = @Content(schema = @Schema(implementation = BookDTO.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Book not found")
            }
    )
    public ResponseEntity<BookDTO> getBookById(@PathVariable Long id) {
        BookDTO dto = bookService.getBookById(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @PostMapping
    @Operation(
            summary = "Create a new book",
            description = "Adds a new book to the system.",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Book has been created successfully.",
                            content = @Content(schema = @Schema(implementation = BookDTO.class))
                    ),
                    @ApiResponse(responseCode = "400", description = "invalid input data.")
            }
    )
    public ResponseEntity<BookDTO> createBook(@Valid @RequestBody CreateBookDTO createBookDTO) {
        BookDTO dto = bookService.createBook(createBookDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update an existing book",
            description = "Update an existing book in the system using unique ID.",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Book has been updated successfully",
                            content = @Content(schema = @Schema(implementation = BookDTO.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Book not found.")
            }
    )
    public ResponseEntity<BookDTO> updateBook(@PathVariable Long id,
                           @RequestBody UpdateBookDTO updateBookDTO) {
        BookDTO dto = bookService.updateBook(id, updateBookDTO);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete a book",
            description = "Delete a book permanently from the system using unique ID.",
            responses = {
                    @ApiResponse(responseCode = "204", description = "Book deleted successfully"),
                    @ApiResponse(responseCode = "404", description = "Book not found")
            }
    )
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) {
        bookService.deleteBook(id);
        return ResponseEntity.noContent().build();
    }
}
