package com.dmitriy.service;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.dto.document_processing.BatchDocumentDtoRq;
import com.dmitriy.entity.Document;
import com.dmitriy.mapper.DocumentMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Сервис пакетной обработки документов для планировщика.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class SchedulerService {

    private final DocumentDomainService documentDomainService;
    private final DocumentBatchService documentBatchService;
    private final DocumentMapper documentMapper;

    private final AuthorDto author = new AuthorDto(
            "System",
            "Auto",
            "company_1@example.ru"
    );

    /**
     * Пакетная отправка документов в статус SUBMITTED.
     */
    public void submitBatch(int batchSize) {
        List<Document> draftDocuments = documentDomainService.findBatchDraft(batchSize);

        if (draftDocuments.size() < batchSize) {
            return;
        }

        BatchDocumentDtoRq batchDocumentsToSubmit = documentMapper.toBatchDto(
                draftDocuments,
                author
        );

        documentBatchService.submit(batchDocumentsToSubmit);
    }

    /**
     * Пакетное утверждение документов.
     */
    public void approveBatch(int batchSize) {
        List<Document> submittedDocuments = documentDomainService.findBatchSubmit(batchSize);

        if (submittedDocuments.size() < batchSize) {
            return;
        }

        BatchDocumentDtoRq documentsToApprove = documentMapper.toBatchDto(
                submittedDocuments,
                author
        );

        documentBatchService.approve(documentsToApprove);
    }
}
