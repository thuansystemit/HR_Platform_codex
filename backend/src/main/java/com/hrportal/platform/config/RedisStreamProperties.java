package com.hrportal.platform.config;

import jakarta.validation.constraints.NotBlank;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

@Validated
@ConfigurationProperties(prefix = "hr-platform.redis.streams")
public record RedisStreamProperties(
        @NotBlank String parserJobs,
        @NotBlank String parserFailedJobs,
        @NotBlank String parserConsumerGroup
) {
}
