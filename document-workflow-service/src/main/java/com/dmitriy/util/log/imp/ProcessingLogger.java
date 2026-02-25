package com.dmitriy.util.log.imp;

import com.dmitriy.util.log.Logger;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * Реализация логирования прогресса обработки.
 */
@Slf4j
@Component
public class ProcessingLogger implements Logger {

    /**
     * Логирует прогресс пакетной обработки.
     */
    public void log(int processed, int batchSize, String operationName) {
        log.info("{} documents {}/{}",operationName, processed, batchSize);
    }
}
