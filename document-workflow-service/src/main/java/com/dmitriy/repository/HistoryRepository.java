package com.dmitriy.repository;

import com.dmitriy.entity.History;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Репозиторий для работы с сущностью History.
 */
public interface HistoryRepository extends JpaRepository<History, Long> {

    /**
     * Находит историю по ID документа.
     *
     * @param documentId ID документа.
     * @return список записей истории.
     */
    List<History> findByDocument_Id(Long documentId);
}
