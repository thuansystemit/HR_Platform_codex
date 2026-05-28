package com.hrportal.platform.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "hr-platform.storage")
public record FileStorageProperties(
        @NotBlank String rootPath
) {
}
