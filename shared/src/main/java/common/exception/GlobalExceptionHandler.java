package common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public class GlobalExceptionHandler {

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<Object> handleBusinessException(BusinessException ex) {
        var code = ex.getErrorCode();

        Map<String, Object> body = new LinkedHashMap<>();
        body.put("timestamp", LocalDateTime.now());
        body.put("status", code.getStatus().value());
        body.put("error", code.getStatus().getReasonPhrase());
        body.put("code", code.getCode());
        body.put("message", code.getMessage());

        return new ResponseEntity<>(body, code.getStatus());
    }
}
