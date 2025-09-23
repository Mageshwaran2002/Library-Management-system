package com.example.library.controller;

import com.example.library.dto.AuthorDTO;
import com.example.library.dto.AuthorPageResponse;
import com.example.library.dto.CreateAuthorDTO;
import com.example.library.dto.UpdateAuthorDTO;
import com.example.library.service.AuthorService;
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
@RequestMapping("/authors")
public class AuthorController {

    @Autowired
    private AuthorService authorService;

    @GetMapping("/all")
    public List<AuthorDTO> getAuthorsNoPagination() {
        return authorService.getAuthor();
    }

    @GetMapping
    public ResponseEntity<AuthorPageResponse> getAuthors(
            @PageableDefault(page = 0, size = 5, sort = "title", direction = Sort.Direction.ASC) Pageable pageable
    ) {
        Page<AuthorDTO> page = authorService.getAuthor(pageable);
        AuthorPageResponse response = new AuthorPageResponse(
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

    @GetMapping("/{id}")
    public ResponseEntity<AuthorDTO> getAuthorById(@PathVariable Long id) {
        AuthorDTO dto = authorService.getAuthorById(id);
        return ResponseEntity.status(HttpStatus.OK).body(dto);

    }

    @PostMapping
    public ResponseEntity<AuthorDTO> createAuthor(@Valid @RequestBody CreateAuthorDTO createAuthorDTO) {
        AuthorDTO dto = authorService.createAuthor(createAuthorDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @PutMapping("/{id}")
    public ResponseEntity<AuthorDTO> updateAuthor(@PathVariable Long id,
                                  @RequestBody UpdateAuthorDTO updateAuthorDTO) {
        AuthorDTO dto = authorService.updateAuthor(id, updateAuthorDTO);
        return ResponseEntity.status(HttpStatus.OK).body(dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAuthor(@PathVariable Long id) {
        authorService.deleteAuthorById(id);
        return ResponseEntity.noContent().build();
    }
}
