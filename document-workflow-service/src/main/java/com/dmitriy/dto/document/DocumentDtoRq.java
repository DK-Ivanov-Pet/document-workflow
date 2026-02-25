package com.dmitriy.dto.document;

import com.dmitriy.dto.author.AuthorDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO запроса на создание документа.
 */
@Data
@AllArgsConstructor
public class DocumentDtoRq {

    @NotNull
    @Valid
    private AuthorDto author;

    @NotBlank
    private String name;
}
