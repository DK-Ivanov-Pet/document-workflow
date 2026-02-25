package com.dmitriy.repository;

import com.dmitriy.entity.Document;
import com.dmitriy.entity.util.DocumentStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Репозиторий для работы с сущностью Document.
 */
public interface DocumentRepository extends JpaRepository<Document, Long> {

    /**
     * Находит документы по списку идентификаторов.
     *
     * @param ids список ID документов.
     * @param pageable параметры пагинации.
     * @return страница документов.
     */
    Page<Document> findByIdIn(List<Long> ids, Pageable pageable);

    /**
     * Возвращает все документы с пагинацией.
     *
     * @param pageable параметры пагинации.
     * @return страница документов.
     */
    Page<Document> findAll(Pageable pageable);

    /**
     * Находит документы по статусу.
     *
     * @param status статус документа.
     * @param pageable параметры пагинации.
     * @return страница документов.
     */
    Page<Document> findAllByStatus(DocumentStatus status, Pageable pageable);
}
