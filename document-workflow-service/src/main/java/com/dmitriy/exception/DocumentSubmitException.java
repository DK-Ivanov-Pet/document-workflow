package com.dmitriy.exception;

import lombok.experimental.StandardException;

/**
 * Исключение при отправке документа на утверждение.
 */
@StandardException
public class DocumentSubmitException extends RuntimeException {
}
