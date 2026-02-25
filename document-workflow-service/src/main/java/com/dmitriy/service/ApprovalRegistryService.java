package com.dmitriy.service;

import com.dmitriy.entity.ApprovalRegistry;
import com.dmitriy.entity.Document;
import com.dmitriy.repository.ApprovalRegistryRepository;
import com.dmitriy.exception.DocumentApproveRegistryException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

/**
 * Сервис для регистрации утвержденных документов в реестре.
 */
@Service
@RequiredArgsConstructor
public class ApprovalRegistryService {

    private final ApprovalRegistryRepository repository;

    /**
     * Сохраняет запись об утвержденном документе в реестре.
     *
     * @param document утвержденный документ.
     * @throws DocumentApproveRegistryException при ошибке сохранения.
     */
    public void registry(Document document) {
        try {
            repository.save(new ApprovalRegistry(document));
        } catch (Exception e) {
            throw new DocumentApproveRegistryException();
        }
    }
}
