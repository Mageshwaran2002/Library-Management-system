package com.example.library.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateAuthorDTO {
    @NotEmpty(message = "Name cannot be empty.")
    private String name;
    @Email(message = "Must be valid email format")
    private String email;
}
