package com.dmitriy.service;

import com.dmitriy.dto.author.AuthorDto;
import com.dmitriy.entity.Author;
import com.dmitriy.exception.ConflictException;
import com.dmitriy.mapper.AuthorMapper;
import com.dmitriy.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

/**
 * Сервис для работы с авторами.
 */
@Service
@RequiredArgsConstructor
public class AuthorService {

    private final AuthorRepository repository;
    private final AuthorMapper mapper;

    /**
     * Возвращает существующего автора по email или создает нового.
     *
     * @param dto DTO автора.
     * @return сущность Author.
     */
    public Author resolveAuthor(AuthorDto dto) {
        return repository.findByEmail(dto.getEmail())
                .orElseGet(
                        () -> save(dto)
                );
    }

    /**
     * Сохраняет нового автора.
     *
     * @param dto DTO автора.
     * @return сохраненный Author.
     */
    private Author save(AuthorDto dto) {
        try {
            return repository.save(mapper.toEntity(dto));
        } catch (DataIntegrityViolationException e) {
            return repository.findByEmail(dto.getEmail())
                    .orElseThrow(ConflictException::new);
        }
    }
}
