package com.dmitriy.scheduler;

import com.dmitriy.service.SchedulerService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

/**
 * Планировщик для пакетного утверждения документов.
 */
@Slf4j
@Component
@RequiredArgsConstructor
public class ApproveScheduler {

    private final SchedulerService service;

    @Value("${app.batch-size}")
    private int batchSize;

    /**
     * Периодически утверждает пакет документов.
     */
    @Scheduled(fixedDelay = 5000)
    public void approveDocumentsBatch() {
        try {
            service.approveBatch(batchSize);
        } catch (Exception e) {
            log.error(e.getMessage(), e);
        }
    }
}
