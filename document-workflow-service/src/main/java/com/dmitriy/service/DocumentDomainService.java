package com.dmitriy.service;

import com.dmitriy.dto.document.DocumentSingleDtoRs;
import com.dmitriy.dto.document.DocumentSummaryDtoRs;
import com.dmitriy.dto.page.PageResponse;
import com.dmitriy.entity.Author;
import com.dmitriy.entity.Document;
import com.dmitriy.entity.util.DocumentStatus;
import com.dmitriy.mapper.DocumentMapper;
import com.dmitriy.repository.DocumentRepository;
import com.dmitriy.exception.ConflictException;
import com.dmitriy.exception.DocumentApproveException;
import com.dmitriy.exception.DocumentNotFoundException;
import com.dmitriy.exception.DocumentSubmitException;
import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.PessimisticLockException;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Доменный сервис для управления бизнес-логикой документов.
 */
@Service
@RequiredArgsConstructor
public class DocumentDomainService {

    private final DocumentRepository repository;
    private final DocumentMapper mapper;

    /**
     * Создает новый документ.
     */
    public long create(String name, Author author) {
        Document document = new Document(author, name, DocumentStatus.DRAFT);
        repository.save(document);
        return document.getId();
    }

    /**
     * Возвращает документ по ID.
     */
    public DocumentSingleDtoRs findById(long id) {
        return mapper.toSingleDtoRs(
                repository.findById(id)
                        .orElseThrow(DocumentNotFoundException::new)
        );
    }

    /**
     * Возвращает документы по списку ID.
     */
    public PageResponse<DocumentSummaryDtoRs> findAllByIds(List<Long> ids, Pageable pageable) {
        return mapper.toPageResponse(repository.findByIdIn(ids, pageable));
    }

    /**
     * Отправляет документ в статус SUBMITTED.
     */
    public void submitDocument(long id) {
        try {
            Document document = repository.findById(id).orElseThrow(DocumentNotFoundException::new);
            document.submit();
        } catch (DocumentSubmitException | OptimisticLockException | PessimisticLockException |
                DataIntegrityViolationException e) {
            throw new ConflictException();
        }
    }

    /**
     * Утверждает документ.
     */
    public Document approveDocument(long id) {
        try {
            Document document = repository.findById(id).orElseThrow(DocumentNotFoundException::new);
            document.approve();
            return document;
        } catch (DocumentApproveException | OptimisticLockException | PessimisticLockException |
                DataIntegrityViolationException e) {
            throw new ConflictException();
        }
    }

    /**
     * Выполняет поиск документов.
     */
    public PageResponse<DocumentSummaryDtoRs> search(Pageable pageable) {
        return mapper.toPageResponse(repository.findAll(pageable));
    }

    /**
     * Возвращает пакет документов в статусе DRAFT.
     */
    public List<Document> findBatchDraft(int batchSize) {
        return repository.findAllByStatus(
                DocumentStatus.DRAFT,
                PageRequest.of(
                        0,
                        batchSize,
                        Sort.by(Sort.Direction.ASC, "id"))
        ).getContent();
    }

    /**
     * Возвращает пакет документов в статусе SUBMITTED.
     */
    public List<Document> findBatchSubmit(int batchSize) {
        return repository.findAllByStatus(
                DocumentStatus.SUBMITTED,
                PageRequest.of(
                        0,
                        batchSize,
                        Sort.by(Sort.Direction.ASC, "id"))
        ).getContent();

    }
}
