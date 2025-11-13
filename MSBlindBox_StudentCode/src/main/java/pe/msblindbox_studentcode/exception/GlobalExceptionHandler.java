package pe.msblindbox_studentcode.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {
    record ErrorBody(String code, String message, int status, Instant timestamp) {}

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ErrorBody> handleApi(ApiException ex){
        return ResponseEntity.status(ex.getStatus())
                .body(new ErrorBody(ex.getCode(), ex.getMessage(), ex.getStatus(), Instant.now()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErrorBody> handleValidation(MethodArgumentNotValidException ex){
        var msg = ex.getBindingResult().getFieldErrors().stream()
                .findFirst().map(f -> f.getField()+" "+f.getDefaultMessage()).orElse("Validation error");
        return ResponseEntity.badRequest()
                .body(new ErrorBody("VALIDATION_ERROR", msg, 400, Instant.now()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorBody> handleOther(Exception ex){
        return ResponseEntity.internalServerError()
                .body(new ErrorBody("INTERNAL_ERROR", ex.getMessage(), 500, Instant.now()));
    }
}