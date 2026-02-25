package com.dmitriy.service;

import com.dmitriy.dto.history.HistoryDtoRs;
import com.dmitriy.entity.Author;
import com.dmitriy.entity.History;
import com.dmitriy.entity.util.ActionType;
import com.dmitriy.mapper.HistoryMapper;
import com.dmitriy.repository.HistoryRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Сервис для работы с историей документов.
 */
@Service
@RequiredArgsConstructor
public class HistoryService {

    private final HistoryRepository repository;
    private final HistoryMapper mapper;

    /**
     * Создает запись истории.
     */
    @Transactional
    public void create(Author author, ActionType type, String comment) {
        repository.save(new History(author, type, comment));
    }

    /**
     * Возвращает историю документа.
     */
    public List<HistoryDtoRs> findByDocumentId(long documentId) {
        return repository.findByDocument_Id(documentId).stream()
                .map(mapper::toDto)
                .toList();
    }
}
