package com.agroflow.irrigation.platform.u202418645.shared.application.result;

public record ApplicationError(String code, String message) {

    public static ApplicationError validationError(String message) {
        return new ApplicationError("VALIDATION_ERROR", message);
    }

    public static ApplicationError notFound(String resourceType, String message) {
        return new ApplicationError("%s_NOT_FOUND".formatted(resourceType.toUpperCase()), message);
    }

    public static ApplicationError conflict(String resourceType, String message) {
        return new ApplicationError("%s_CONFLICT".formatted(resourceType.toUpperCase()), message);
    }

    public static ApplicationError businessRuleViolation(String message) {
        return new ApplicationError("BUSINESS_RULE_VIOLATION", message);
    }

    public static ApplicationError unexpected(String message) {
        return new ApplicationError("UNEXPECTED_ERROR", message);
    }
}