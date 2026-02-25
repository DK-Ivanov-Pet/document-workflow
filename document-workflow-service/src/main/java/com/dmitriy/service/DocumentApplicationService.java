package com.dmitriy.service;

import com.dmitriy.aop.annotation.WorkTimeLogger;
import com.dmitriy.dto.document.DocumentDtoRq;
import com.dmitriy.dto.document.DocumentSingleDtoRs;
import com.dmitriy.dto.document.DocumentSummaryDtoRs;
import com.dmitriy.dto.document_processing.DocumentProcessingDtoRs;
import com.dmitriy.dto.document_processing.util.DocumentProcessingStatus;
import com.dmitriy.dto.history.HistoryDtoRs;
import com.dmitriy.dto.page.PageResponse;
import com.dmitriy.dto.page.PageableRq;
import com.dmitriy.entity.Author;
import com.dmitriy.entity.Document;
import com.dmitriy.entity.util.ActionType;
import com.dmitriy.mapper.PageableMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Сервис для управления документами.
 */
@Service
@RequiredArgsConstructor
public class DocumentApplicationService {

    private final DocumentDomainService documentDomainService;
    private final AuthorService authorService;
    private final HistoryService historyService;
    private final ApprovalRegistryService approvalRegistryService;
    private final PageableMapper pageableMapper;

    /**
     * Создает новый документ.
     *
     * @param dto DTO документа.
     * @return ID созданного документа.
     */
    @WorkTimeLogger
    @Transactional()
    public long create(DocumentDtoRq dto) {
        Author author = authorService.resolveAuthor(dto.getAuthor());

        return documentDomainService.create(dto.getName(), author);
    }

    /**
     * Возвращает документ по ID с историей.
     *
     * @param id ID документа.
     * @return DTO документа.
     */
    public DocumentSingleDtoRs getById(long id) {
        DocumentSingleDtoRs dto = documentDomainService.findById(id);

        List<HistoryDtoRs> historyDto = historyService.findByDocumentId(id);
        dto.setHistory(historyDto);

        return dto;
    }

    /**
     * Возвращает документы по списку ID.
     *
     * @param ids список ID.
     * @param pageableRq параметры пагинации.
     * @return страница документов.
     */
    public PageResponse<DocumentSummaryDtoRs> getAllByIds(List<Long> ids, PageableRq pageableRq) {
        Pageable pageable = pageableMapper.toPageable(pageableRq);
        return documentDomainService.findAllByIds(ids, pageable);
    }

    /**
     * Отправляет документ на утверждение.
     *
     * @param id ID документа.
     * @param author автор операции.
     * @return результат обработки.
     */
    @Transactional
    public DocumentProcessingDtoRs submitOne(long id, Author author) {
        documentDomainService.submitDocument(id);
        historyService.create(author, ActionType.SUBMIT, "submit success for document: %s".formatted(id));
        return new DocumentProcessingDtoRs(id, DocumentProcessingStatus.SUCCESS);
    }

    /**
     * Утверждает документ.
     *
     * @param id ID документа.
     * @param author автор операции.
     * @return результат обработки.
     */
    @Transactional
    public DocumentProcessingDtoRs approveOne(long id, Author author) {
        Document document = documentDomainService.approveDocument(id);
        historyService.create(author, ActionType.APPROVE, "approve success for document: %s".formatted(id));
        approvalRegistryService.registry(document);
        return new DocumentProcessingDtoRs(id, DocumentProcessingStatus.SUCCESS);
    }

    /**
     * Поиск документов.
     *
     * @param pageableRq параметры пагинации.
     * @return страница документов.
     */
    public PageResponse<DocumentSummaryDtoRs> search(PageableRq pageableRq) {
        Pageable pageable = pageableMapper.toPageable(pageableRq);
        return documentDomainService.search(pageable);
    }
}
