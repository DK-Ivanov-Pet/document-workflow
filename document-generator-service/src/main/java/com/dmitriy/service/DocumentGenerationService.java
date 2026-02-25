package com.dmitriy.service;

import com.dmitriy.client.DocumentGeneratorClient;
import com.dmitriy.dto.AuthorDto;
import com.dmitriy.dto.DocumentDtoRq;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

/**
 * Сервис для создания документов.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class DocumentGenerationService {

    private final DocumentGeneratorClient documentGeneratorClient;

    @Value("${app.count}")
    private int documentsCount;

    @Value("${app.path}")
    private String url;

    /**
     * Создает указанное количество документов и отправляет их через DocumentGeneratorClient.
     */
    public void createDocuments() {
        log.info("Total request count: {}", documentsCount);

        AuthorDto authorDto = new AuthorDto(
                "Dmitriy",
                "Ivanov",
                "my-mail@pochta.ru"
        );
        for (int i = 0; i < documentsCount; i++) {
            DocumentDtoRq documentDtoRq = new DocumentDtoRq(authorDto, "document: %s".formatted(i));
            documentGeneratorClient.send(url, documentDtoRq);
        }
    }
}
