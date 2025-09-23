package com.example.library.service.impl;

import com.example.library.dto.BookDTO;
import com.example.library.dto.CreateBookDTO;
import com.example.library.dto.UpdateBookDTO;
import com.example.library.entity.Author;
import com.example.library.entity.Book;
import com.example.library.exception.AuthorNotFoundException;
import com.example.library.exception.BookNotFoundException;
import com.example.library.mapper.BookMapper;
import com.example.library.repository.AuthorRepository;
import com.example.library.repository.BookRepository;
import com.example.library.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;


    @Override
    public List<BookDTO> getAllBooks() {
        return bookRepository.findAll().stream()
                .map(BookMapper::response)
                .collect(Collectors.toList());
    }

    @Override
    public Page<BookDTO> getAllBooks(Pageable pageable) {
        Page<Book> page = bookRepository.findAll(pageable);
        return page.map(BookMapper::response);
    }

    @Override
    public List<BookDTO> getBooksByAuthor(String author) {
        return bookRepository.findByAuthor_Name(author).stream()
                .map(BookMapper::response)
                .collect(Collectors.toList());
    }

    @Override
    public BookDTO getBookById(Long id) {
        Book b = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with the id: " + id));
        return BookMapper.response(b);
    }

    @Override
    public BookDTO createBook(CreateBookDTO createBookDTO) {
        if (bookRepository.existsByIsbn(createBookDTO.getIsbn())) {
            throw new IllegalArgumentException("ISBN already found");
        }

        Book b = BookMapper.toEntity(createBookDTO);

        Author author = authorRepository.findById(createBookDTO.getAuthorId())
                .orElseThrow(() -> new AuthorNotFoundException("Author does not exist by the id: " + createBookDTO.getAuthorId()));

        b.setAuthor(author);

        Book saved = bookRepository.save(b);
        return BookMapper.response(saved);

    }
    @Override
    public BookDTO updateBook(Long id, UpdateBookDTO updateBookDTO) {
        Book existing = bookRepository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book not found with the id: " + id));
        BookMapper.updateExisting(updateBookDTO, existing);

        if (updateBookDTO.getAuthorId() != null) {
            Author author = authorRepository.findById(updateBookDTO.getAuthorId())
                    .orElseThrow(() -> new AuthorNotFoundException("Author does not exist by the id: " + updateBookDTO.getAuthorId()));
            existing.setAuthor(author);
        }

        Book saved = bookRepository.save(existing);
        return BookMapper.response(saved);
    }

    @Override
    public void deleteBook(Long id) {
        if(!bookRepository.existsById(id)) {
            throw new BookNotFoundException("Book not found with the id: " + id);
        }
        bookRepository.deleteById(id);
    }
}
