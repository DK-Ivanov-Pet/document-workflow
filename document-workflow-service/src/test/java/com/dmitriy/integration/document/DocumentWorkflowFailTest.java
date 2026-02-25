package com.dmitriy.integration.document;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.dto.document.DocumentDtoRq;
import com.dmitriy.dto.document_processing.BatchDocumentDtoRq;
import com.dmitriy.entity.Document;
import com.dmitriy.entity.util.DocumentStatus;
import com.dmitriy.integration.AbstractTestcontainersTest;
import com.dmitriy.repository.ApprovalRegistryRepository;
import com.dmitriy.repository.DocumentRepository;
import com.dmitriy.repository.HistoryRepository;
import com.dmitriy.service.DocumentApplicationService;
import com.dmitriy.service.DocumentBatchService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
public class DocumentWorkflowFailTest extends AbstractTestcontainersTest {

    @Autowired
    private DocumentApplicationService documentService;

    @Autowired
    private DocumentBatchService documentBatchService;

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private HistoryRepository historyRepository;

    @MockitoSpyBean
    private ApprovalRegistryRepository registryRepository;

    @Test
    @DisplayName("Ошибка записи в регистр при approve")
    void testApproveFailed() {
        AuthorDto authorDto = new AuthorDto("Ivan","Ivanov", "ivan@test.com");
        long id = documentService.create(new DocumentDtoRq(authorDto, "Test document"));

        documentBatchService.submit(new BatchDocumentDtoRq(List.of(id), authorDto));

        Mockito.doThrow(new RuntimeException("Registry failure"))
                .when(registryRepository)
                .save(Mockito.any());

        documentBatchService.approve(new BatchDocumentDtoRq(List.of(id), authorDto));

        Document document = documentRepository.findById(id).orElseThrow();

        assertThat(document.getStatus()).isEqualTo(DocumentStatus.SUBMITTED);
        assertThat(historyRepository.findAll()).hasSize(1);
        assertThat(registryRepository.findAll()).isEmpty();
    }
}
