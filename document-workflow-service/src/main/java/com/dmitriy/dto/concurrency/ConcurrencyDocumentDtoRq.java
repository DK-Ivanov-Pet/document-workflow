package com.dmitriy.dto.concurrency;

import com.dmitriy.dto.author.AuthorDto;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO запроса на конкурентное создание документа.
 */
@Data
@AllArgsConstructor
public class ConcurrencyDocumentDtoRq {

    @Min(0)
    private long id;

    @Min(1)
    private int threads;

    @Min(1)
    private int attempts;

    @NotNull
    @Valid
    private AuthorDto authorDto;
}
