package com.example.library.mapper;

import com.example.library.dto.BookDTO;
import com.example.library.dto.BorrowingInfoDTO;
import com.example.library.dto.CreateBookDTO;
import com.example.library.dto.UpdateBookDTO;
import com.example.library.entity.Book;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {
    // GET request
    public static BookDTO response(Book b) {
        if (b == null) {
            return null;
        }
        BookDTO bookDTO = new BookDTO();
        bookDTO.setId(b.getId());
        bookDTO.setTitle(b.getTitle());
        bookDTO.setIsbn(b.getIsbn());

        if (b.getAuthor() != null) {
            bookDTO.setAuthorName(b.getAuthor().getName());
        }
        b.getBorrowings().forEach(books -> {
            String info = "Borrowed:" + books.getBorrowedDate()
                    + ", Returned:" + books.getReturnedDate()
                    + ", Status:" + books.getStatus();

            String bookIdAsString = String.valueOf(books.getBook().getId());
            bookDTO.getBorrowings().add(
                    new BorrowingInfoDTO(bookIdAsString, info)
            );
        });

        return bookDTO;
    }

    // Create
    public static Book toEntity(CreateBookDTO createBookDTO) {
        if (createBookDTO == null){
            return null;
        }
        Book b = new Book();
        b.setTitle(createBookDTO.getTitle());
        b.setIsbn(createBookDTO.getIsbn());

        return b;
    }

    public static void updateExisting(UpdateBookDTO updateBookDTO, Book existing) {
        if (updateBookDTO == null) {
            return;
        }
        existing.setTitle(updateBookDTO.getTitle());
        existing.setIsbn(updateBookDTO.getIsbn());
    }
}
