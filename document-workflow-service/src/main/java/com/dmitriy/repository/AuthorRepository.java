package com.dmitriy.repository;

import com.dmitriy.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Репозиторий для работы с сущностью Author.
 */
public interface AuthorRepository extends JpaRepository<Author, Long> {

    /**
     * Находит автора по email.
     *
     * @param email email автора.
     * @return Optional с найденным автором.
     */
    Optional<Author> findByEmail(String email);
}
