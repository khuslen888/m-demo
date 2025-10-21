package com.example.demo.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Data
@Configuration
@ConfigurationProperties(prefix = "m-demo-service")
public class DemoConfig {
    private String name;
    private String version;
    private String message;
    // TODO task 1.2 configuration binding
}
