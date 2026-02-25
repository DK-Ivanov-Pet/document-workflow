package com.dmitriy.dto.document_processing;

import com.dmitriy.dto.document_processing.util.DocumentProcessingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO результата обработки документа.
 */
@Data
@AllArgsConstructor
public class DocumentProcessingDtoRs {
    private long id;
    private DocumentProcessingStatus status;
}
