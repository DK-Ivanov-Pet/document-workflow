package com.dmitriy.aop.logging;

import com.dmitriy.aop.annotation.ProgressLogging;
import com.dmitriy.dto.DocumentDtoRq;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.Arrays;

/**
 * Аспект для логирования прогресса создания документов.
 */
@Slf4j
@Aspect
@Component
public class DocumentProgressLoggingAspect {

    /**
     * Логирует успешное создание документа или исключение, если оно произошло.
     *
     * @param joinPoint Контекст выполнения метода.
     * @param progressLogging Аннотация ProgressLogging.
     * @return Результат выполнения метода.
     * @throws Throwable Пробрасывает исключение метода, если оно произошло.
     */
    @Order(Ordered.HIGHEST_PRECEDENCE)
    @Around("@annotation(progressLogging)")
    public Object logDocumentsCreationProgress(ProceedingJoinPoint joinPoint, ProgressLogging progressLogging) throws Throwable {
        Object[] args = joinPoint.getArgs();

        DocumentDtoRq dto = Arrays.stream(args)
                .filter(arg -> arg instanceof DocumentDtoRq)
                .map(arg -> (DocumentDtoRq) arg)
                .findFirst()
                .orElse(null);

        try {
            Object result = joinPoint.proceed();

            if (dto != null) {
                log.info("Document {} created successfully", dto.getName());
            }

            return result;

        } catch (Throwable t) {
            if (dto != null) {
                log.error("An exception occurred while creating document {}", dto.getName());
            }
            throw t;
        }
    }
}
