package com.dmitriy.exception;

import lombok.experimental.StandardException;

/**
 * Исключение для отсутствующего документа.
 */
@StandardException
public class DocumentNotFoundException extends RuntimeException{
}
