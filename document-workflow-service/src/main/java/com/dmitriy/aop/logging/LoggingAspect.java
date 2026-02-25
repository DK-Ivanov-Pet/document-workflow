package com.dmitriy.aop.logging;

import com.dmitriy.aop.annotation.WorkTimeLogger;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Аспект для логирования времени работы методов с аннотацией WorkTimeLogger.
 */
@Slf4j
@Component
@Aspect
public class LoggingAspect {

    /**
     * Логирует время выполнения метода.
     *
     * @param joinPoint Контекст выполнения метода.
     * @param workTimeLogger Аннотация WorkTimeLogger.
     * @return Результат выполнения метода.
     * @throws Throwable Пробрасывает исключение метода, если оно произошло.
     */
    @Order(Ordered.HIGHEST_PRECEDENCE)
    @Around("@annotation(workTimeLogger)")
    public Object logWorkTIme(ProceedingJoinPoint joinPoint, WorkTimeLogger workTimeLogger) throws Throwable {
        long start = System.nanoTime();

        try {

            return joinPoint.proceed();

        } finally {
            long duration = (System.nanoTime() - start) / 1_000_000;

            String className = joinPoint.getTarget().getClass().getSimpleName();
            String methodName = joinPoint.getSignature().getName();

            log.info("Execution time: {}.{}() took {} ms", className, methodName, duration);
        }
    }
}
