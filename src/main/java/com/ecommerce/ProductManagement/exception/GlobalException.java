package com.ecommerce.ProductManagement.exception;

import com.ecommerce.ProductManagement.DTO.ErrorResponseDTO;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.JwtException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InsufficientAuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalException {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationErrors(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(err -> errors.put(err.getField()+"Error", err.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidCredentials(BadCredentialsException ex){
        return ResponseEntity.status(401).body(new ErrorResponseDTO(ex.getMessage(),401));
    }
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorResponseDTO> handleArgumentError(IllegalArgumentException ex){
        return ResponseEntity.badRequest().body(new ErrorResponseDTO("invalid argument(s)",400));
    }
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleNoUser(UsernameNotFoundException ex){
        return ResponseEntity.badRequest().body(new ErrorResponseDTO(ex.getMessage(),400));
    }
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponseDTO> handleUnauthorised(AccessDeniedException ex){
        return ResponseEntity.status(403).body(new ErrorResponseDTO("Unauthorised access",403));
    }
    @ExceptionHandler(ExpiredJwtException.class)
    public ResponseEntity<ErrorResponseDTO> handleExpiredToken(JwtException ex){
        return ResponseEntity.status(401).body(new ErrorResponseDTO("token is expired. Please login again",401));
    }

    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ErrorResponseDTO> handleInvalidToken(JwtException ex){
        return ResponseEntity.status(401).body(new ErrorResponseDTO("Invalid token",401));
    }

    @ExceptionHandler(ProductNotFound.class)
    public  ResponseEntity<ErrorResponseDTO> handleProductNotFound(ProductNotFound ex){
        return ResponseEntity.badRequest().body(new ErrorResponseDTO("No product found",400));
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErrorResponseDTO> handleHttpRequestMethodError(NoResourceFoundException ex){
        return ResponseEntity.status(404).body(new ErrorResponseDTO("Page not found",404));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponseDTO> handleNotReadable(HttpMessageNotReadableException ex){
        return ResponseEntity.status(400).body(new ErrorResponseDTO("Send valid JSON input in request",400));
    }

    @ExceptionHandler(CategoryNotFound.class)
    public ResponseEntity<ErrorResponseDTO> handleNoCategory(CategoryNotFound ex){
        return ResponseEntity.status(400).body(new ErrorResponseDTO(ex.getMessage(),400));
    }

    @ExceptionHandler(UserAlreadyExists.class)
    public ResponseEntity<ErrorResponseDTO> handleUserExists(UserAlreadyExists ex){
        return ResponseEntity.status(400).body(new ErrorResponseDTO(ex.getMessage(),400));
    }


}
