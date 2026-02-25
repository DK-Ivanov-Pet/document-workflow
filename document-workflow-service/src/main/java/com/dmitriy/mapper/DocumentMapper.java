package com.dmitriy.mapper;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.dto.document.DocumentDtoRq;
import com.dmitriy.dto.document.DocumentSingleDtoRs;
import com.dmitriy.dto.document.DocumentSummaryDtoRs;
import com.dmitriy.dto.document_processing.BatchDocumentDtoRq;
import com.dmitriy.dto.page.PageResponse;
import com.dmitriy.entity.Document;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.springframework.data.domain.Page;

import java.util.List;

/**
 * Mapper для сущности Document.
 */
@Mapper(componentModel = "spring", uses = AuthorMapper.class)
public interface DocumentMapper {

    /**
     * Преобразует DTO запроса создания документа в сущность Document.
     * Поле author игнорируется и должно устанавливаться отдельно.
     *
     * @param dto DTO запроса.
     * @return сущность Document.
     */
    @Mapping(target = "author", ignore = true)
    Document toEntity(DocumentDtoRq dto);

    /**
     * Преобразует сущность Document в DTO одного документа.
     * Поле history игнорируется и заполняется отдельно.
     *
     * @param entity сущность Document.
     * @return DTO одного документа.
     */
    @Mapping(target = "history", ignore = true)
    DocumentSingleDtoRs toSingleDtoRs(Document entity);

    /**
     * Преобразует сущность Document в краткое DTO.
     *
     * @param entity сущность Document.
     * @return DTO краткой информации о документе.
     */
    DocumentSummaryDtoRs toSummaryDtoRs(Document entity);

    /**
     * Преобразует страницу сущностей Document в страницу DTO.
     *
     * @param page страница документов.
     * @return страница DTO документов.
     */
    default Page<DocumentSummaryDtoRs> toDto(Page<Document> page) {
        return page.map(this::toSummaryDtoRs);
    }

    /**
     * Преобразует страницу сущностей Document в PageResponse.
     *
     * @param page страница документов.
     * @return PageResponse с DTO.
     */
    default PageResponse<DocumentSummaryDtoRs> toPageResponse(Page<Document> page) {
        Page<DocumentSummaryDtoRs> dtoPage = toDto(page);

        return new PageResponse<>(
                dtoPage.getContent(),
                dtoPage.getNumber(),
                dtoPage.getSize(),
                dtoPage.getTotalElements(),
                dtoPage.getTotalPages(),
                dtoPage.hasNext(),
                dtoPage.hasPrevious()
        );
    }

    /**
     * Формирует BatchDocumentDtoRq из списка документов.
     *
     * @param documents список документов.
     * @param author автор операции.
     * @return BatchDocumentDtoRq или null, если список пуст.
     */
    default BatchDocumentDtoRq toBatchDto(List<Document> documents, AuthorDto author) {
        if (documents == null || documents.isEmpty()) {
            return null;
        }

        List<Long> ids = documents.stream()
                .map(Document::getId)
                .toList();

        return new BatchDocumentDtoRq(ids, author);
    }
}
