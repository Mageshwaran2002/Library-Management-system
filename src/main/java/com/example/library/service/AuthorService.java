package com.example.library.service;

import com.example.library.dto.AuthorDTO;
import com.example.library.dto.CreateAuthorDTO;
import com.example.library.dto.UpdateAuthorDTO;
import com.example.library.entity.Author;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface AuthorService {
    List<AuthorDTO> getAuthor();
    Page<AuthorDTO> getAuthor(Pageable pageable);
    AuthorDTO getAuthorById(Long id);
    AuthorDTO createAuthor(CreateAuthorDTO createAuthorDTO);
    AuthorDTO updateAuthor(Long id, UpdateAuthorDTO updateAuthorDTO);
    void deleteAuthorById(Long id);
}
