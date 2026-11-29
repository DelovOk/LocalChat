package ru.Novoselov_Leonid.LocalChat.exception;

import com.fasterxml.jackson.annotation.JsonInclude;

import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApiErrorResponse {
    private String message;
    private Map<String, String> errors;

    private ApiErrorResponse(String message) {
        this.message = message;
    }

    private ApiErrorResponse(String message, Map<String, String> errors) {
        this.message = message;
        this.errors = errors;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public Map<String, String> getErrors() {
        return errors;
    }

    public void setErrors(Map<String, String> errors) {
        this.errors = errors;
    }

    public static ApiErrorResponse create(Throwable e) {
        return new ApiErrorResponse(e.getMessage());
    }

    public static ApiErrorResponse create(String message) {
        return new ApiErrorResponse(message);
    }

    public static ApiErrorResponse create(String message, Map<String, String> errors) {
        return new ApiErrorResponse(message, errors);
    }
}
