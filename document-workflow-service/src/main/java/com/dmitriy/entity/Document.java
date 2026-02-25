package com.dmitriy.entity;

import com.dmitriy.entity.util.DocumentStatus;
import com.dmitriy.exception.DocumentApproveException;
import com.dmitriy.exception.DocumentSubmitException;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.UUID;

/**
 * Сущность документа.
 */
@Entity
@Table(name = "documents")
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Document {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Version
    private Long version;

    @Column(nullable = false, unique = true, updatable = false)
    private UUID uuid;

    @ManyToOne
    @JoinColumn(name = "author_id", nullable = false)
    private Author author;

    @Column(nullable = false)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private DocumentStatus status;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    public Document(Author author, String name, DocumentStatus status) {
        this.author = author;
        this.name = name;
        this.status = status;
    }

    @PrePersist
    protected void prePersist() {
        if (uuid == null) {
            uuid = UUID.randomUUID();
        }
    }

    /**
     * Отправляет документ на утверждение.
     */
    public void submit() {
        if (!status.equals(DocumentStatus.DRAFT)) {
            throw new DocumentSubmitException("Submit error");
        }
        status = DocumentStatus.SUBMITTED;
    }

    /**
     * Утверждает документ.
     */
    public void approve() {
        if (!status.equals(DocumentStatus.SUBMITTED)) {
            throw new DocumentApproveException("Approve error");
        }
        status = DocumentStatus.APPROVED;
    }
}
