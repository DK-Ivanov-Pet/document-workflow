package com.dmitriy.dto.document;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.entity.util.DocumentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.Instant;
import java.util.UUID;

/**
 * DTO для возврата пачки документов.
 */
@Data
@AllArgsConstructor
public class DocumentSummaryDtoRs {
    private long id;
    private UUID uuid;
    private AuthorDto author;
    private String name;
    private DocumentStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}
