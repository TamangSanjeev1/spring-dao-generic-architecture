package spring.generic.architecture.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.REQUESTED_RANGE_NOT_SATISFIABLE)
public class NotInRangeException extends RuntimeException{
    public NotInRangeException(String message) {
        super(message);
    }

    public NotInRangeException(String s, Exception ex) {
        super(s,ex);
    }
}