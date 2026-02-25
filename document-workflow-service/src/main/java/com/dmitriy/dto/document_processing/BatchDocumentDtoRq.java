package com.dmitriy.dto.document_processing;

import com.dmitriy.dto.author.AuthorDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

/**
 * DTO пакетного запроса документов.
 */
@Data
@AllArgsConstructor
public class BatchDocumentDtoRq {

    @NotEmpty
    private List<@Min(1) @Max(1000) Long> ids;

    @NotNull
    @Valid
    private AuthorDto author;
}
