package com.example.library.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorPageResponse {
    private List<AuthorDTO> contents;
    private long totalElements;      // total rows matching the query
    private int totalPages;          // total pages (ceil(totalElements / pageSize))
    private int currentPage;         // current page index (0-based)
    private int pageSize;            // requested page size
    private boolean first;           // is this the first page?
    private boolean last;            // is this the last page?
    private int numberOfElements;
}
