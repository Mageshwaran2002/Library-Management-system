package com.example.library.service.impl;

import com.example.library.dto.AuthorDTO;
import com.example.library.dto.CreateAuthorDTO;
import com.example.library.dto.UpdateAuthorDTO;
import com.example.library.entity.Author;
import com.example.library.exception.AuthorNotFoundException;
import com.example.library.mapper.AuthorMapper;
import com.example.library.repository.AuthorRepository;
import com.example.library.service.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public List<AuthorDTO> getAuthor() {
        return authorRepository.findAll().stream().map(AuthorMapper::response)
                .collect(Collectors.toList());
    }

    @Override
    public Page<AuthorDTO> getAuthor(Pageable pageable) {
        Page<Author> page = authorRepository.findAll(pageable);

        return page.map(AuthorMapper::response);
    }

    @Override
    public AuthorDTO getAuthorById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException("Author does not exist by this id: " + id));
        return AuthorMapper.response(author);
    }

    @Override
    public AuthorDTO createAuthor(CreateAuthorDTO createAuthorDTO) {
        Author author = AuthorMapper.toEntity(createAuthorDTO);
        Author saved = authorRepository.save(author);

        return AuthorMapper.response(saved);
    }

    @Override
    public AuthorDTO updateAuthor(Long id, UpdateAuthorDTO updateAuthorDTO) {
        Author existing = authorRepository.findById(id)
                .orElseThrow(() -> new AuthorNotFoundException("Author does not exist by this id: " + id));

        AuthorMapper.updateExisting(updateAuthorDTO, existing);
        Author author = authorRepository.save(existing);

        return AuthorMapper.response(author);
    }

    @Override
    public void deleteAuthorById(Long id) {
        if (!authorRepository.existsById(id)) {
            throw new AuthorNotFoundException("Author does not exist by this id: " + id);
        }
        authorRepository.deleteById(id);
    }
}
