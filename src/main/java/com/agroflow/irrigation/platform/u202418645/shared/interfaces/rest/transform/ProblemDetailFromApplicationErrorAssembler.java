package com.agroflow.irrigation.platform.u202418645.shared.interfaces.rest.transform;

import com.agroflow.irrigation.platform.u202418645.shared.application.result.ApplicationError;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import java.net.URI;

public final class ProblemDetailFromApplicationErrorAssembler {

    private ProblemDetailFromApplicationErrorAssembler() {
    }

    public static ResponseEntity<ProblemDetail> toResponseFromApplicationError(ApplicationError error) {
        HttpStatusCode status = toStatusFromErrorCode(error.code());
        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(status, error.message());
        problemDetail.setType(URI.create("/api/v1/errors/" + toSlug(status)));
        problemDetail.setTitle(resolveTitle(status));
        problemDetail.setProperty("code", error.code());
        problemDetail.setProperty("message", error.message());
        return ResponseEntity.status(status).body(problemDetail);
    }

    public static HttpStatusCode toStatusFromErrorCode(String errorCode) {
        if (errorCode == null) return HttpStatus.INTERNAL_SERVER_ERROR;
        if (errorCode.equals("VALIDATION_ERROR")) return HttpStatus.BAD_REQUEST;
        if (errorCode.endsWith("_NOT_FOUND")) return HttpStatus.NOT_FOUND;
        if (errorCode.endsWith("_CONFLICT")) return HttpStatus.CONFLICT;
        if (errorCode.equals("BUSINESS_RULE_VIOLATION")) return HttpStatus.UNPROCESSABLE_ENTITY;
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

    private static String toSlug(HttpStatusCode status) {
        return switch (status.value()) {
            case 400 -> "validation-error";
            case 404 -> "not-found";
            case 409 -> "conflict";
            case 422 -> "business-rule-violation";
            default -> "unexpected-error";
        };
    }

    private static String resolveTitle(HttpStatusCode status) {
        return switch (status.value()) {
            case 400 -> "Validation Error";
            case 404 -> "Resource Not Found";
            case 409 -> "Resource Conflict";
            case 422 -> "Business Rule Violation";
            default -> "Internal Server Error";
        };
    }
}