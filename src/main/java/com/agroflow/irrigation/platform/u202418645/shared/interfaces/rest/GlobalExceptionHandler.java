package com.agroflow.irrigation.platform.u202418645.shared.interfaces.rest;

import com.agroflow.irrigation.platform.u202418645.shared.application.result.ApplicationError;
import com.agroflow.irrigation.platform.u202418645.shared.interfaces.rest.transform.ProblemDetailFromApplicationErrorAssembler;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.net.URI;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidation(MethodArgumentNotValidException ex) {
        String detail = "Request validation failed.";
        var invalidParams = ex.getBindingResult().getFieldErrors().stream()
                .map(err -> Map.of("field", err.getField(), "message", String.valueOf(err.getDefaultMessage())))
                .toList();

        ProblemDetail problem = ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, detail);
        problem.setType(URI.create("/api/v1/errors/validation-error"));
        problem.setTitle("Validation Error");
        problem.setProperty("code", "VALIDATION_ERROR");
        problem.setProperty("message", detail);
        problem.setProperty("invalidParams", invalidParams);
        return ResponseEntity.badRequest().body(problem);
    }

    @ExceptionHandler({IllegalArgumentException.class, HttpMessageNotReadableException.class})
    public ResponseEntity<ProblemDetail> handleBadRequest(Exception ex) {
        String message = ex instanceof IllegalArgumentException ? ex.getMessage() : "Invalid supply order request data.";
        var error = ApplicationError.validationError(message);
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ProblemDetail> handleUnexpected(Exception ex) {
        var error = ApplicationError.unexpected(ex.getMessage() != null ? ex.getMessage() : "Unexpected error.");
        return ProblemDetailFromApplicationErrorAssembler.toResponseFromApplicationError(error);
    }
}