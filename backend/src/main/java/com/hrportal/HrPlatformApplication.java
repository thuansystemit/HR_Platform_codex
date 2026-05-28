package com.hrportal;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan
public class HrPlatformApplication {

    public static void main(String[] args) {
        SpringApplication.run(HrPlatformApplication.class, args);
    }
}
