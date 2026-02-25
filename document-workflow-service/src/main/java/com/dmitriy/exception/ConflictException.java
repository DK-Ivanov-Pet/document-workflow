package com.dmitriy.exception;

import lombok.experimental.StandardException;

/**
 * Исключение для конфликта при обработке документа.
 */
@StandardException
public class ConflictException extends RuntimeException {
}
