package com.dmitriy;

import com.dmitriy.service.DocumentGenerationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

/**
 * Главный класс для запуска приложения генерации документов.
 */
@Slf4j
@SpringBootApplication
public class DocumentGeneratorRunner {
    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(DocumentGeneratorRunner.class);
        context.getBean(DocumentGenerationService.class).createDocuments();
    }
}