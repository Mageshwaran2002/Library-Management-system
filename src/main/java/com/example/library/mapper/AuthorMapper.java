package com.example.library.mapper;

import com.example.library.dto.AuthorDTO;
import com.example.library.dto.CreateAuthorDTO;
import com.example.library.dto.UpdateAuthorDTO;
import com.example.library.entity.Author;
import org.springframework.stereotype.Component;

import java.util.stream.Collectors;

@Component
public class AuthorMapper {
    public static AuthorDTO response(Author author) {
        if (author == null) {
            return null;
        }
        AuthorDTO authorDTO = new AuthorDTO();
        authorDTO.setId(author.getId());
        authorDTO.setName(author.getName());
        authorDTO.setEmail(author.getEmail());

        if (author.getBooks() !=  null) {
            authorDTO.setBooks(author.getBooks().stream().map(book -> book.getTitle()).collect(Collectors.toList()));
        }

        return authorDTO;
    }

    public static Author toEntity(CreateAuthorDTO createAuthorDTO) {
        if (createAuthorDTO == null) return null;
        Author author = new Author();
        author.setName(createAuthorDTO.getName());
        author.setEmail(createAuthorDTO.getEmail());

        return author;
    }

    public static void updateExisting(UpdateAuthorDTO updateAuthorDTO, Author existing) {
        if (updateAuthorDTO == null) return;

        existing.setName(updateAuthorDTO.getName());
        existing.setEmail(updateAuthorDTO.getEmail());
    }
}
