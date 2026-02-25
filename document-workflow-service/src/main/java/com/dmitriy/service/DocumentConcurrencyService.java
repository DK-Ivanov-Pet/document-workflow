package com.dmitriy.service;

import com.dmitriy.dto.concurrency.ConcurrencyDocumentDtoRq;
import com.dmitriy.dto.concurrency.ConcurrencyDocumentDtoRs;
import com.dmitriy.dto.document.DocumentSingleDtoRs;
import com.dmitriy.dto.document_processing.util.DocumentProcessingStatus;
import com.dmitriy.entity.Author;
import com.dmitriy.exception.ConflictException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * Сервис для проверки конкурентного утверждения документа.
 */
@Service
@RequiredArgsConstructor
public class DocumentConcurrencyService {

    private final DocumentApplicationService documentApplicationService;
    private final DocumentDomainService documentDomainService;
    private final AuthorService authorService;

    /**
     * Выполняет конкурентные попытки утверждения документа.
     *
     * @param dto параметры теста конкурентности.
     * @return результат выполнения.
     */
    public ConcurrencyDocumentDtoRs check(ConcurrencyDocumentDtoRq dto) {

        Author author = authorService.resolveAuthor(dto.getAuthorDto());

        try (ExecutorService pool = Executors.newFixedThreadPool(dto.getThreads())) {

            List<Callable<DocumentProcessingStatus>> tasks = new ArrayList<>();

            for (int i = 0; i < dto.getAttempts(); i++) {
                tasks.add(() -> {
                    try {
                        documentApplicationService.approveOne(dto.getId(), author);
                        return DocumentProcessingStatus.SUCCESS;
                    } catch (ConflictException e) {
                        return DocumentProcessingStatus.CONFLICT;
                    }
                });
            }

            List<Future<DocumentProcessingStatus>> futures = pool.invokeAll(tasks);
            List<DocumentProcessingStatus> list = futures.stream()
                    .map(this::getFuture)
                    .toList();

            long successCount = list.stream()
                    .filter(DocumentProcessingStatus.SUCCESS::equals)
                    .count();

            long conflictCount = list.stream()
                    .filter(DocumentProcessingStatus.CONFLICT::equals)
                    .count();

            DocumentSingleDtoRs document = documentDomainService.findById(dto.getId());

            return new ConcurrencyDocumentDtoRs(successCount, conflictCount, document.getStatus());

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Извлекает результат из Future.
     */
    private DocumentProcessingStatus getFuture(Future<DocumentProcessingStatus> future) {
        try {
            return future.get();

        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
