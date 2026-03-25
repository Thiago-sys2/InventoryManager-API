package thiago.github.InventoryManagement.exceptions;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionsHandler {

    @ExceptionHandler(ApiExceptions.class)
    public ResponseEntity<?> handlerApiExceptions(ApiExceptions ex) {
        var body = new java.util.HashMap<String, Object>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", ex.getHttpStatus().value());
        body.put("error", ex.getHttpStatus().getReasonPhrase());
        body.put("message", ex.getMessage());

        return ResponseEntity
                .status(ex.getHttpStatus())
                .body(body);
    }
}
