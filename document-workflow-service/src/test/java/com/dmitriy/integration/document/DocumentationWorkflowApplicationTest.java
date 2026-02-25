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
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(MockitoExtension.class)
class DocumentationWorkflowApplicationTest extends AbstractTestcontainersTest {

    @Autowired
    private DocumentApplicationService documentService;

    @Autowired
    private DocumentBatchService documentBatchService;

    @Autowired
    private DocumentRepository documentRepository;

    @Autowired
    private HistoryRepository historyRepository;

    @Autowired
    private ApprovalRegistryRepository registryRepository;

    private final AuthorDto authorDto = new AuthorDto(
            "Ivan",
            "Ivanov",
            "ivan@test.com");

    @AfterEach
    void cleanUp() {
        registryRepository.deleteAll();
        historyRepository.deleteAll();
        documentRepository.deleteAll();
    }

    @Test
    @DisplayName("Успешное прохождение документом всего цикла")
    void testDocumentHappyPath() {
        DocumentDtoRq createRq = new DocumentDtoRq(authorDto, "Test document");

        long id = documentService.create(createRq);

        documentBatchService.submit(new BatchDocumentDtoRq(List.of(id), authorDto));
        documentBatchService.approve(new BatchDocumentDtoRq(List.of(id), authorDto));

        Document document = documentRepository.findById(id).orElseThrow();

        assertThat(document.getStatus()).isEqualTo(DocumentStatus.APPROVED);
        assertThat(historyRepository.findAll()).hasSize(2);
        assertThat(registryRepository.findAll()).hasSize(1);
    }

    @Test
    @DisplayName("Успешный пакетный submit")
    void testBatchSubmitSuccess() {
        long id1 = documentService.create(new DocumentDtoRq(authorDto, "Doc 1"));
        long id2 = documentService.create(new DocumentDtoRq(authorDto, "Doc 2"));

        documentBatchService.submit(new BatchDocumentDtoRq(List.of(id1, id2), authorDto));

        List<Document> documents = documentRepository.findAllById(List.of(id1, id2));

        assertThat(documents).allMatch(d -> d.getStatus() == DocumentStatus.SUBMITTED);
        assertThat(historyRepository.findAll()).hasSize(2);
        assertThat(registryRepository.findAll()).isEmpty();
    }

    @Test
    @DisplayName("Успешный пакетный approve")
    void testBatchApproveSuccess() {
        long id1 = documentService.create(new DocumentDtoRq(authorDto, "Doc 1"));
        long id2 = documentService.create(new DocumentDtoRq(authorDto, "Doc 2"));

        documentBatchService.submit(new BatchDocumentDtoRq(List.of(id1), authorDto));
        documentBatchService.approve(new BatchDocumentDtoRq(List.of(id1, id2), authorDto));

        Document doc1 = documentRepository.findById(id1).orElseThrow();
        Document doc2 = documentRepository.findById(id2).orElseThrow();

        assertThat(doc1.getStatus()).isEqualTo(DocumentStatus.APPROVED);
        assertThat(doc2.getStatus()).isEqualTo(DocumentStatus.DRAFT);
        assertThat(historyRepository.findAll()).hasSize(2);
        assertThat(registryRepository.findAll()).hasSize(1);
    }
}