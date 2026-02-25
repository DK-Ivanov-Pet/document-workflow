package com.dmitriy.dto.concurrency;

import com.dmitriy.entity.util.DocumentStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO ответа при конкурентном создании документа.
 */
@Data
@AllArgsConstructor
public class ConcurrencyDocumentDtoRs {
    private long successCount;
    private long conflictCount;
    private DocumentStatus finalDocumentStatus;
}
