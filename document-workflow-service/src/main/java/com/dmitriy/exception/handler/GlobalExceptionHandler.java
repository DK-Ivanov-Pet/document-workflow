package com.dmitriy.exception.handler;

import com.dmitriy.exception.ConflictException;
import com.dmitriy.exception.DocumentNotFoundException;
import com.dmitriy.exception.SortTypeValidationException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;

/**
 * Глобальный обработчик исключений для REST контроллеров.
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final String DOCUMENT_NOT_FOUND_TEXT = "не найдено";
    private static final String DOCUMENT_PROCESSING_CONFLICT_TEXT = "конфликт/недопустимая операция";
    private static final String OTHER_EXCEPTION_TEXT = "Внутренняя ошибка сервера. Мы работаем над ее устранением!";

    /**
     * Обработка исключения DocumentNotFoundException.
     */
    @ExceptionHandler(DocumentNotFoundException.class)
    public ResponseEntity<String> handleDocumentNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(DOCUMENT_NOT_FOUND_TEXT);
    }

    /**
     * Обработка исключения ConflictException.
     */
    @ExceptionHandler(ConflictException.class)
    public ResponseEntity<String> handleProcessingConflict() {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(DOCUMENT_PROCESSING_CONFLICT_TEXT);
    }

    /**
     * Обработка ошибок валидации аргументов метода.
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidationException(MethodArgumentNotValidException e) {
        List<String> errors = e.getBindingResult().getFieldErrors().stream()
                .map(error -> "%s: %s".formatted(
                        error.getField(),
                        error.getDefaultMessage()
                ))
                .toList();
        return ResponseEntity.badRequest().body(Map.of("code", "VALIDATION_ERROR", "errors", errors));
    }

    /**
     * Обработка ошибок валидации ограничений.
     */
    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<?> handleConstraintViolationException(ConstraintViolationException e) {

        List<String> errors = e.getConstraintViolations()
                .stream()
                .map(error -> "%s: %s".formatted(
                        error.getPropertyPath(),
                        error.getMessage()
                ))
                .toList();

        return ResponseEntity.badRequest().body(Map.of("code", "VALIDATION_ERROR", "errors", errors));
    }

    /**
     * Обработка ошибок валидации типа сортировки.
     */
    @ExceptionHandler(SortTypeValidationException.class)
    public ResponseEntity<?> handleSortTypeValidationException(SortTypeValidationException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("code", "VALIDATION_ERROR", "error", e.getSortType()));
    }

    /**
     * Обработка всех остальных исключений.
     */
    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleOtherException(Exception e) {
        log.error(e.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(OTHER_EXCEPTION_TEXT);
    }
}
