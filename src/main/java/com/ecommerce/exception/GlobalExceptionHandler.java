package com.ecommerce.exception;

import com.ecommerce.payloads.ApiResponseMessage;
import io.jsonwebtoken.JwtException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ApiResponseMessage> resourceNotFoundHandler(ResourceNotFoundException ex) {
        ApiResponseMessage message = ApiResponseMessage.builder()
                .message(ex.getMessage())
                .status(HttpStatus.NOT_FOUND)
                .success(true)
                .data(null)
                .build();
        return new ResponseEntity<>(message, HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(BadApiException.class)
    public ResponseEntity<ApiResponseMessage> badApiExceptionHandler(BadApiException ex){
        ApiResponseMessage message = ApiResponseMessage.builder()
        .message(ex.getMessage())
                .status(HttpStatus.BAD_REQUEST)
                .success(true)
                .data(null)
                .build();
        return new ResponseEntity<>(message, HttpStatus.BAD_REQUEST);

    }
    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<ApiResponseMessage> userNotFoundExceptionHandler(UsernameNotFoundException exception){
        ApiResponseMessage user_not_found = ApiResponseMessage.builder()
                .success(true)
                .status(HttpStatus.NOT_FOUND)
                .data(null)
                .message("User Not Found")
                .build();
        return new ResponseEntity<>(user_not_found,HttpStatus.NOT_FOUND);
    }
    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<ApiResponseMessage> authenticationExceptionHandler(AuthenticationException exception){
        ApiResponseMessage invalid_credentials = ApiResponseMessage.builder()
                .message("Invalid Credentials")
                .data(null)
                .status(HttpStatus.UNAUTHORIZED)
                .success(true)
                .build();
        return new ResponseEntity<>(invalid_credentials,HttpStatus.UNAUTHORIZED);
    }
    @ExceptionHandler(JwtException.class)
    public ResponseEntity<ApiResponseMessage> jwtExceptionExceptionHandler(JwtException exception){
        ApiResponseMessage apiResponseMessage = ApiResponseMessage.builder()
                .success(true)
                .data(null)
                .message("Invalid Token")
                .status(HttpStatus.UNAUTHORIZED)
                .build();
        return new ResponseEntity<>(apiResponseMessage,HttpStatus.UNAUTHORIZED);
    }
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ApiResponseMessage> accessDeniedExceptionHandler(AccessDeniedException exception){
        ApiResponseMessage responseMessage = ApiResponseMessage.builder()
                .status(HttpStatus.FORBIDDEN)
                .data(null)
                .message("You Do Not Have Permission!")
                .success(true)
                .build();
        return new ResponseEntity<>(responseMessage,HttpStatus.FORBIDDEN);
    }
//    @ExceptionHandler(Exception.class)
//    public ResponseEntity<ApiResponseMessage> internalExceptionHandler(Exception exception){
//        ApiResponseMessage responseMessage = ApiResponseMessage.builder()
//                .status(HttpStatus.INTERNAL_SERVER_ERROR)
//                .data(null)
//                .message("Internal Error")
//                .success(true)
//                .build();
//        return new ResponseEntity<>(responseMessage,HttpStatus.INTERNAL_SERVER_ERROR);
//    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,Object>>  methodArgumentNotFoundArgument(MethodArgumentNotValidException ex){
       Map<String, Object> hashMap = new HashMap<>();
        List<ObjectError> allErrors = ex.getBindingResult().getAllErrors();
        allErrors.stream().forEach(objectError -> {
            String defaultMessage = objectError.getDefaultMessage();
            String field = ((FieldError) objectError).getField();;
            hashMap.put(field,defaultMessage);
        });
        return new ResponseEntity<>(hashMap,HttpStatus.BAD_REQUEST);
    }



//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<Map<String, Object>> methodArgumentNotValidExceptionHandler(MethodArgumentNotValidException ex) {
//        List<ObjectError> allErrors = ex.getBindingResult().getAllErrors();
//        Map<String, Object> response = new HashMap<>();
//        allErrors.stream().forEach(objectError -> {
//            String message = objectError.getDefaultMessage();
//            String field = ((FieldError) objectError).getField();
//
//            response.put(field, message);
//        });
//
//        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
//    }
}
