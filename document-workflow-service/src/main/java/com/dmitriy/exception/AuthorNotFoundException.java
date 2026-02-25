package com.dmitriy.exception;

import lombok.experimental.StandardException;

/**
 * Исключение для отсутствующего автора.
 */
@StandardException
public class AuthorNotFoundException extends RuntimeException {
}
