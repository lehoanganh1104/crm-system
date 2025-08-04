package common.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    USER_NOT_FOUND("USR_404", "User not found", HttpStatus.NOT_FOUND),
    USER_ALREADY_EXISTS("USR_409", "User already exists", HttpStatus.CONFLICT),

    INVALID_USER("USR_400", "Invalid user input", HttpStatus.BAD_REQUEST),

    BAD_REQUEST("GEN_400", "Bad request", HttpStatus.BAD_REQUEST),
    INTERNAL_ERROR("GEN_500", "Internal server error", HttpStatus.INTERNAL_SERVER_ERROR);

    private final String code;
    private final String message;
    private final HttpStatus status;

    ErrorCode(String code, String message, HttpStatus status) {
        this.code = code;
        this.message = message;
        this.status = status;
    }
}
