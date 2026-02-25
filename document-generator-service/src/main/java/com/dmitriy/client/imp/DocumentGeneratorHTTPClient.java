package com.dmitriy.client.imp;

import com.dmitriy.aop.annotation.ProgressLogging;
import com.dmitriy.client.DocumentGeneratorClient;
import com.dmitriy.dto.DocumentDtoRq;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.util.retry.Retry;

import java.time.Duration;

/**
 * HTTP клиент для отправки запросов генератору документов.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class DocumentGeneratorHTTPClient implements DocumentGeneratorClient {

    private final WebClient webClient;

    /**
     * Отправляет DTO документа на указанный URI.
     *
     * @param uri URI для отправки документа.
     * @param dto DTO документа для отправки.
     */
    @ProgressLogging
    @Override
    public void send(String uri, DocumentDtoRq dto) {
        webClient.post()
                .uri(uri)
                .bodyValue(dto)
                .retrieve()
                .onStatus(
                        HttpStatusCode::isError,
                        clientResponse -> clientResponse
                                .bodyToMono(String.class)
                                .map(body -> new RuntimeException("Ошибка" + body))
                )
                .toBodilessEntity()
                .retryWhen(
                        Retry.backoff(Long.MAX_VALUE, Duration.ofSeconds(5))
                                .maxBackoff(Duration.ofMinutes(1))
                                .doBeforeRetry(signal ->
                                        log.warn("Retry attempt: {}",
                                                signal.totalRetries() + 1))
                )
                .block();
    }
}
