package com.dmitriy.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO автора документа.
 */
@Data
@AllArgsConstructor
public class AuthorDto {
    private String firstName;
    private String lastName;
    private String email;
}
