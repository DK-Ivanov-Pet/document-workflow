package com.dmitriy.client;

import com.dmitriy.dto.DocumentDtoRq;

/**
 * Интерфейс клиента генератора документов.
 */
public interface DocumentGeneratorClient {

    /**
     * Отправляет DTO документа на указанный URI.
     *
     * @param uri URI для отправки документа.
     * @param dto DTO документа для отправки.
     */
    void send(String uri, DocumentDtoRq dto);
}
