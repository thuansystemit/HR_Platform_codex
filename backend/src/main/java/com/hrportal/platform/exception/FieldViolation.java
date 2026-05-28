package com.hrportal.platform.exception;

public record FieldViolation(
        String field,
        String message
) {
}
