package com.example.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "jwt")
@Data
public class JWTConfig {
    private String AdminSecretKey;
    private Long AdminTtl;
    private String AdminTokenName;
    private String UserSecretKey;
    private Long UserTtl;
    private String UserTokenName;
}
