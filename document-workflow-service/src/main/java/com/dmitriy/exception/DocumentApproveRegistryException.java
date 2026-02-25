package com.dmitriy.exception;

import lombok.experimental.StandardException;

/**
 * Исключение при ошибке реестра утвержденных документов.
 */
@StandardException
public class DocumentApproveRegistryException extends RuntimeException {
}
