package common.exception;

public class InvalidResourceException extends BusinessException {
  public InvalidResourceException(ErrorCode errorCode) {
    super(errorCode);
  }
}
