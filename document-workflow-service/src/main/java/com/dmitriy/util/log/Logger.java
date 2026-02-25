package com.dmitriy.util.log;

/**
 * Интерфейс логирования прогресса обработки.
 */
public interface Logger {

    /**
     * Логирует состояние обработки.
     *
     * @param processed количество обработанных элементов.
     * @param batchSize общий размер пакета.
     * @param operationName название операции.
     */
    void log(int processed, int batchSize, String operationName);
}
