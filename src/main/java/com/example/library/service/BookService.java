package com.example.library.service;

import com.example.library.dto.BookDTO;
import com.example.library.dto.CreateBookDTO;
import com.example.library.dto.UpdateBookDTO;
import com.example.library.entity.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface BookService {
    List<BookDTO> getAllBooks();
    Page<BookDTO> getAllBooks(Pageable pageable);
    List<BookDTO> getBooksByAuthor(String author);
    BookDTO getBookById(Long id);
    BookDTO createBook(CreateBookDTO createBookDT);
    BookDTO updateBook(Long id, UpdateBookDTO updateBookDTO);
    void deleteBook(Long id);
}
