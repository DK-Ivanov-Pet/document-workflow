package com.dmitriy.repository;

import com.dmitriy.entity.ApprovalRegistry;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Репозитории JPA для работы с сущностями.
 */
public interface ApprovalRegistryRepository extends JpaRepository<ApprovalRegistry, Long> {
}
