package thiago.github.InventoryManagement.exceptions;

import org.springframework.http.HttpStatus;

public class ApiExceptions extends RuntimeException{

    private final HttpStatus status;

    public ApiExceptions(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getHttpStatus() {
        return status;
    }
}
