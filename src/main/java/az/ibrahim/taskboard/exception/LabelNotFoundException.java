package az.ibrahim.taskboard.exception;

import org.springframework.http.HttpStatus;

public class LabelNotFoundException extends BusinessException {
    public LabelNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND);
    }
}