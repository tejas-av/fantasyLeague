package com.fantasyleague.fantasyleague.exception;

import com.fantasyleague.fantasyleague.dto.BusinessValidationErrorResponse;
import com.fantasyleague.fantasyleague.dto.ValidationErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import com.fantasyleague.fantasyleague.dto.ErrorResponse;
import org.springframework.web.bind.MethodArgumentNotValidException;
import com.fantasyleague.fantasyleague.exception.PlayerNotFoundException;

import java.util.Map;
import java.util.stream.Collectors;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(FantasyTeamNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleFantasyTeamNotFound(
            FantasyTeamNotFoundException exception) {

        ErrorResponse response = new ErrorResponse(
                404,
                "Not Found",
                exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }

    @ExceptionHandler(PlayerNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePlayerNotFound(
            PlayerNotFoundException exception) {

        ErrorResponse response = new ErrorResponse(
                404,
                "Not Found",
                exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(response);
    }
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleValidationError(
            MethodArgumentNotValidException exception) {

        Map<String, String> fieldErrors = exception
                .getBindingResult()
                .getFieldErrors()
                .stream()
                .collect(Collectors.toMap(
                        FieldError::getField,
                        FieldError::getDefaultMessage,
                        (first, second) -> first
                ));

        ValidationErrorResponse response =
                new ValidationErrorResponse(
                        400,
                        "Bad Request",
                        fieldErrors
                );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponse> handleIllegalArgument(
            IllegalArgumentException exception) {

        ErrorResponse response = new ErrorResponse(
                400,
                "Bad Request",
                exception.getMessage()
        );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }

    @ExceptionHandler(BusinessValidationException.class)
    public ResponseEntity<BusinessValidationErrorResponse>
    handleBusinessValidation(
            BusinessValidationException exception) {

        BusinessValidationErrorResponse response =
                new BusinessValidationErrorResponse(
                        400,
                        "Bad Request",
                        exception.getErrors()
                );

        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(response);
    }
}