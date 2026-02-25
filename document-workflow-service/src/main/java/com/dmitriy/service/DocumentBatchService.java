package com.dmitriy.service;

import com.dmitriy.aop.annotation.WorkTimeLogger;
import com.dmitriy.dto.document_processing.BatchDocumentDtoRq;
import com.dmitriy.dto.document_processing.DocumentProcessingDtoRs;
import com.dmitriy.dto.document_processing.util.DocumentProcessingStatus;
import com.dmitriy.entity.Author;
import com.dmitriy.exception.ConflictException;
import com.dmitriy.exception.DocumentApproveRegistryException;
import com.dmitriy.exception.DocumentNotFoundException;
import com.dmitriy.util.log.Logger;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

/**
 * Сервис пакетной обработки документов.
 */
@Service
@RequiredArgsConstructor
public class DocumentBatchService {

    private final DocumentApplicationService documentApplicationService;
    private final AuthorService authorService;
    private final Logger processingLogger;

    /**
     * Пакетная отправка документов.
     *
     * @param dto пакетный запрос.
     * @return список результатов.
     */
    @WorkTimeLogger
    public List<DocumentProcessingDtoRs> submit(BatchDocumentDtoRq dto) {

        return processBatch(dto, this::submitOne, "Submit");
    }

    /**
     * Обработка одного документа при отправке.
     */
    private DocumentProcessingDtoRs submitOne(long id, Author author) {
        try {
            return documentApplicationService.submitOne(id, author);
        } catch (ConflictException e) {
            return new DocumentProcessingDtoRs(id, DocumentProcessingStatus.CONFLICT);
        } catch (DocumentNotFoundException e) {
            return new DocumentProcessingDtoRs(id, DocumentProcessingStatus.NOT_FOUND);
        }
    }

    /**
     * Пакетное утверждение документов.
     *
     * @param dto пакетный запрос.
     * @return список результатов.
     */
    @WorkTimeLogger
    public List<DocumentProcessingDtoRs> approve(BatchDocumentDtoRq dto) {
        return processBatch(dto, this::approveOne, "Approve");
    }

    /**
     * Обработка одного документа при утверждении.
     */
    private DocumentProcessingDtoRs approveOne(long id, Author author) {
        try {
            return documentApplicationService.approveOne(id, author);
        } catch (ConflictException e) {
            return new DocumentProcessingDtoRs(id, DocumentProcessingStatus.CONFLICT);
        } catch (DocumentNotFoundException e) {
            return new DocumentProcessingDtoRs(id, DocumentProcessingStatus.NOT_FOUND);
        } catch (DocumentApproveRegistryException e) {
            return new DocumentProcessingDtoRs(id, DocumentProcessingStatus.REGISTRY_ERROR);
        }
    }

    /**
     * Общий механизм пакетной обработки.
     */
    private List<DocumentProcessingDtoRs> processBatch(
            BatchDocumentDtoRq dto,
            BiFunction<Long, Author, DocumentProcessingDtoRs> processor,
            String operationName) {
        Author author = authorService.resolveAuthor(dto.getAuthor());
        List<DocumentProcessingDtoRs> results = new ArrayList<>();
        int processed = 0;

        for (Long id : dto.getIds()) {
            DocumentProcessingDtoRs result = processor.apply(id, author);
            results.add(result);
            processed++;
            processingLogger.log(processed, dto.getIds().size(), operationName);
        }

        return results;
    }
}
