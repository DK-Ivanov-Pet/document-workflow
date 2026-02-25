package com.dmitriy.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Свойства конфигурации генератора документов.
 */
@Data
@Component
@ConfigurationProperties(prefix = "generator")
public class GeneratorProperties {
    private String baseUrl;
    int connectTimeoutMs;
    int readTimeoutMs;
}
