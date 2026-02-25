package com.dmitriy.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO документа для отправки на генерацию.
 */
@Data
@AllArgsConstructor
public class DocumentDtoRq {
    private AuthorDto author;
    private String name;
}
