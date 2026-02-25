package com.dmitriy.dto.document;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.dto.history.HistoryDtoRs;
import com.dmitriy.entity.util.DocumentStatus;
import lombok.Data;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * DTO для возврата одного документа.
 */
@Data
public class DocumentSingleDtoRs {
    private long id;
    private UUID uuid;
    private AuthorDto author;
    private String name;
    private DocumentStatus status;
    private Instant createdAt;
    private Instant updatedAt;
    private List<HistoryDtoRs> history;

    public DocumentSingleDtoRs(long id, UUID uuid, AuthorDto author, String name, DocumentStatus status, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.uuid = uuid;
        this.author = author;
        this.name = name;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }
}
