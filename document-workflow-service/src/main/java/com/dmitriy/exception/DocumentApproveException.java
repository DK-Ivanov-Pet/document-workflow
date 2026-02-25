package com.dmitriy.exception;

import lombok.experimental.StandardException;

/**
 * Исключение при попытке утверждения документа.
 */
@StandardException
public class DocumentApproveException extends RuntimeException{
}
