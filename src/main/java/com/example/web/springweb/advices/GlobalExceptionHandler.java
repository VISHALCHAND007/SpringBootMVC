package com.example.web.springweb.advices;

import com.example.web.springweb.exceptions.DepartmentNotFoundException;
import com.example.web.springweb.exceptions.ResourceNotFoundException;
import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<APIResponse<?>> resourceNotFound(ResourceNotFoundException exception) {
        APIResponse<?> response = getAPIResponse(APIError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<APIResponse<?>> handleError(Exception exception) {
        APIResponse<?> response = getAPIResponse(APIError.builder().status(HttpStatus.INTERNAL_SERVER_ERROR).message(exception.getMessage()).build());
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<APIResponse<?>> unhandledArgumentsException(MethodArgumentNotValidException exception) {
        List<String> errors = exception.getAllErrors().stream().map(DefaultMessageSourceResolvable::getDefaultMessage).toList();
        APIError error = APIError.builder().status(HttpStatus.BAD_REQUEST).message("Input Validation Failed.").subErrors(errors).build();
        APIResponse<?> response = getAPIResponse(error);
        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(DepartmentNotFoundException.class)
    public ResponseEntity<APIResponse<?>> departmentNotFoundException(DepartmentNotFoundException exception) {
        APIResponse<?> response = getAPIResponse(APIError.builder().status(HttpStatus.NOT_FOUND).message(exception.getMessage()).build());
        return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
    }

    public APIResponse<?> getAPIResponse(APIError error) {
        return new APIResponse<>(error);
    }
}
