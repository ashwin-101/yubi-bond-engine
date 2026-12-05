package com.yubi.bond.exception;
import org.springframework.http.*; import org.springframework.web.bind.MethodArgumentNotValidException; import org.springframework.web.bind.annotation.*; import java.time.*; import java.util.*;
@RestControllerAdvice public class ApiExceptionHandler {
 @ExceptionHandler({IllegalArgumentException.class}) @ResponseStatus(HttpStatus.BAD_REQUEST) Map<String,Object> illegal(IllegalArgumentException e){return error("INVALID_INPUT",e.getMessage());}
 @ExceptionHandler(MethodArgumentNotValidException.class) @ResponseStatus(HttpStatus.BAD_REQUEST) Map<String,Object> validation(MethodArgumentNotValidException e){String m=e.getBindingResult().getFieldErrors().stream().findFirst().map(x->x.getField()+" "+x.getDefaultMessage()).orElse("request validation failed");return error("VALIDATION_FAILED",m);}
 @ExceptionHandler(Exception.class) @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR) Map<String,Object> other(Exception e){return error("INTERNAL_ERROR","An unexpected error occurred");}
 private Map<String,Object> error(String code,String message){return Map.of("timestamp", Instant.now().toString(),"code",code,"message",message);}
}
