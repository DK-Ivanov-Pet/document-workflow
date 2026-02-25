package com.dmitriy.controller;

import com.dmitriy.dto.concurrency.ConcurrencyDocumentDtoRq;
import com.dmitriy.dto.concurrency.ConcurrencyDocumentDtoRs;
import com.dmitriy.service.DocumentConcurrencyService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST контроллер для проверки конкурентного создания документов.
 */
@RestController
@RequestMapping("/concurrency/document")
@RequiredArgsConstructor
public class DocumentConcurrencyController {

    private final DocumentConcurrencyService documentConcurrencyService;

    /**
     * Проверяет конкурентное создание документа.
     *
     * @param dtoRq DTO запроса.
     * @return DTO ответа с результатами.
     */
    @PostMapping()
    public ResponseEntity<ConcurrencyDocumentDtoRs> check(@Valid @RequestBody ConcurrencyDocumentDtoRq dtoRq) {
        ConcurrencyDocumentDtoRs dtoRs = documentConcurrencyService.check(dtoRq);

        return ResponseEntity.ok(dtoRs);
    }
}
