package spring.generic.architecture.exceptions;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;
import spring.generic.architecture.dto.generic.ExceptionDto;

import java.io.File;
import java.util.Date;

/**
 * Developer: Sanjeev Tamang
 * Controller Advice for API general exceptions.
 */
@org.springframework.web.bind.annotation.ControllerAdvice
@RestController
@Slf4j
public class ControllerAdvice extends ResponseEntityExceptionHandler {
    @ExceptionHandler(Exception.class)
    public final ResponseEntity<Object> handleAllExceptions(Exception ex, WebRequest request){
        ExceptionDto exceptionResponse = new ExceptionDto(new Date(), ex.getMessage(), request.getDescription(false));
        log.error(exceptionResponse.getMessage());
        log.error(exceptionResponse.getDetails());
        return new ResponseEntity<>("Something went wrong", HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(NotFoundExceptions.class)
    public final ResponseEntity<Object> notFoundException(NotFoundExceptions ex, WebRequest request){
        ExceptionDto exceptionResponse = new ExceptionDto(new Date(), ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(exceptionResponse, HttpStatus.EXPECTATION_FAILED);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request) {
        StringBuilder stringBuilder = new StringBuilder("");
        for (ObjectError error : ex.getBindingResult().getAllErrors()){
            stringBuilder.append(error.getDefaultMessage() + "\n");
        }

        ExceptionDto exceptionResponse = new ExceptionDto(new Date(), "Validation Failed: \n" + stringBuilder.toString() , ex.getBindingResult().toString());
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AlreadyExistsException.class)
    public final ResponseEntity<Object> alreadyExistsException(AlreadyExistsException ex, WebRequest request){
        ExceptionDto exceptionResponse = new ExceptionDto(new Date(), ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(exceptionResponse, HttpStatus.NOT_ACCEPTABLE);
    }

    @ExceptionHandler(NotInRangeException.class)
    public final ResponseEntity<Object> notInRangeException(NotInRangeException ex, WebRequest request){
        ExceptionDto exceptionResponse = new ExceptionDto(new Date(), ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(exceptionResponse, HttpStatus.REQUESTED_RANGE_NOT_SATISFIABLE);
    }

    @ExceptionHandler(BadRequestException.class)
    public final ResponseEntity<Object> badRequestException(BadRequestException ex, WebRequest request){
        ExceptionDto exceptionResponse = new ExceptionDto(new Date(), ex.getMessage(), request.getDescription(false));
        return new ResponseEntity<>(exceptionResponse, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(FileException.class)
    public final ResponseEntity<Object> fileException(File ex, WebRequest request){
        ExceptionDto exceptionResponse = new ExceptionDto(new Date(), ex.getName(), request.getDescription(false));
        return new ResponseEntity<>(exceptionResponse, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
