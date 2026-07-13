package az.ibrahim.taskboard.exception;

import org.springframework.http.HttpStatus;

public class LabelAlreadyExistsException extends BusinessException {
    public LabelAlreadyExistsException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}