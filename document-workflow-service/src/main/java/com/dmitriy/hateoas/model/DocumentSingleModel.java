package com.dmitriy.hateoas.model;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.dto.document.DocumentSingleDtoRs;
import com.dmitriy.dto.history.HistoryDtoRs;
import com.dmitriy.entity.util.DocumentStatus;
import lombok.Getter;
import lombok.Setter;
import org.springframework.hateoas.RepresentationModel;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

/**
 * HATEOAS модель одиночного документа.
 */
@Getter
@Setter
public class DocumentSingleModel extends RepresentationModel<DocumentSingleModel> {
    private long id;
    private UUID uuid;
    private AuthorDto author;
    private String name;
    private DocumentStatus status;
    private Instant createdAt;
    private Instant updatedAt;
    private List<HistoryDtoRs> history;

    public DocumentSingleModel(DocumentSingleDtoRs dto) {
        this.id = dto.getId();
        this.uuid = dto.getUuid();
        this.author = dto.getAuthor();
        this.name = dto.getName();
        this.status = dto.getStatus();
        this.createdAt = dto.getCreatedAt();
        this.updatedAt = dto.getUpdatedAt();
        this.history = dto.getHistory();
    }
}
