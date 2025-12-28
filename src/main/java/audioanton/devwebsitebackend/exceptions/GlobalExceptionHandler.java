package audioanton.devwebsitebackend.exceptions;

import org.springframework.context.support.DefaultMessageSourceResolvable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, String>> handleException(Exception exception) {
        exception.printStackTrace();
        return ResponseEntity.internalServerError()
                .body(Map.of("error", "Unexpected error ocurred. Staff has been notified."));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, List<String>>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception) {
        return ResponseEntity.badRequest()
                .body(
                        Map.of(
                                "Errors",
                                exception.getAllErrors().stream().map(
                                        DefaultMessageSourceResolvable::getDefaultMessage
                                ).toList()
                        )
                );
    }
}
