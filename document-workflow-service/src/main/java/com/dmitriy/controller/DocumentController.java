package com.dmitriy.controller;

import com.dmitriy.dto.document.DocumentDtoRq;
import com.dmitriy.dto.document.DocumentSingleDtoRs;
import com.dmitriy.dto.document.DocumentSummaryDtoRs;
import com.dmitriy.dto.document_processing.BatchDocumentDtoRq;
import com.dmitriy.dto.document_processing.DocumentProcessingDtoRs;
import com.dmitriy.dto.page.PageResponse;
import com.dmitriy.dto.page.PageableRq;
import com.dmitriy.hateoas.assembler.DocumentOperationModelAssembler;
import com.dmitriy.hateoas.assembler.DocumentSingleModelAssembler;
import com.dmitriy.hateoas.assembler.PageResponseModelAssembler;
import com.dmitriy.hateoas.model.DocumentSingleModel;
import com.dmitriy.hateoas.model.PageResponseModel;
import com.dmitriy.service.DocumentApplicationService;
import com.dmitriy.service.DocumentBatchService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

/**
 * Основной REST контроллер для работы с документами.
 */
@Validated
@RestController
@RequestMapping("/document")
@RequiredArgsConstructor
public class DocumentController {

    private final DocumentApplicationService documentApplicationService;
    private final DocumentBatchService documentBatchService;
    private final DocumentSingleModelAssembler documentSingleModelAssembler;
    private final PageResponseModelAssembler<DocumentSummaryDtoRs> pageResponseModelAssembler;
    private final DocumentOperationModelAssembler documentOperationModelAssembler;

    /**
     * Создает новый документ.
     *
     * @param dto DTO документа.
     * @return ResponseEntity с информацией о созданной операции.
     */
    @PostMapping
    public ResponseEntity<RepresentationModel<?>> create(@Valid @RequestBody DocumentDtoRq dto) {
        long id = documentApplicationService.create(dto);

        return ResponseEntity
                .created(URI.create("/document/%s".formatted(id)))
                .body(documentOperationModelAssembler.toOperation());
    }

    /**
     * Получает документ по ID.
     *
     * @param id ID документа.
     * @return ResponseEntity с моделью документа.
     */
    @GetMapping("/{id}")
    public ResponseEntity<DocumentSingleModel> getById(@PathVariable @Min(1) long id) {
        DocumentSingleDtoRs doc = documentApplicationService.getById(id);

        return ResponseEntity.ok(documentSingleModelAssembler.toModel(doc));
    }

    /**
     * Получает все документы по списку ID.
     *
     * @param ids Список ID документов.
     * @param pageableRq Параметры страницы.
     * @return ResponseEntity с моделью страниц документов.
     */
    @GetMapping("/all")
    public ResponseEntity<PageResponseModel<DocumentSummaryDtoRs>> getAllByIds(
            @RequestParam(required = false) List<@Min(1) Long> ids,
            @Valid @ModelAttribute PageableRq pageableRq) {
        PageResponse<DocumentSummaryDtoRs> allByIdsDocs = documentApplicationService.getAllByIds(ids, pageableRq);

        return ResponseEntity.ok(pageResponseModelAssembler.toModel(allByIdsDocs));
    }

    /**
     * Отправляет документы на обработку.
     *
     * @param dtoRq DTO для пакетной обработки документов.
     * @return Список DTO результатов обработки.
     */
    @PostMapping("/submit")
    public ResponseEntity<List<DocumentProcessingDtoRs>> submit(@Valid @RequestBody BatchDocumentDtoRq dtoRq) {
        List<DocumentProcessingDtoRs> submittedDocs = documentBatchService.submit(dtoRq);

        return ResponseEntity.ok(submittedDocs);
    }

    /**
     * Подтверждает документы.
     *
     * @param dtoRq DTO для пакетного утверждения документов.
     * @return Список DTO результатов утверждения.
     */
    @PostMapping("/approve")
    public ResponseEntity<List<DocumentProcessingDtoRs>> approve(@Valid @RequestBody BatchDocumentDtoRq dtoRq) {
        List<DocumentProcessingDtoRs> approvedDocs = documentBatchService.approve(dtoRq);

        return ResponseEntity.ok(approvedDocs);
    }

    /**
     * Поиск документов с пагинацией.
     *
     * @param pageableRq Параметры страницы.
     * @return Страница с DTO документов.
     */
    @GetMapping
    public ResponseEntity<PageResponseModel<DocumentSummaryDtoRs>> search(
            @Valid @ModelAttribute  PageableRq pageableRq) {
        PageResponse<DocumentSummaryDtoRs> pageOfDocs = documentApplicationService.search(pageableRq);

        return ResponseEntity.ok(pageResponseModelAssembler.toModel(pageOfDocs));
    }
}
