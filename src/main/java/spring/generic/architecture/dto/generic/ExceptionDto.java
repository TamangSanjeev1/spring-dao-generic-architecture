package spring.generic.architecture.dto.generic;

import lombok.Getter;
import lombok.Setter;

import java.util.Date;

/**
 * Developer: Sanjeev Tamang
 * Generic Exception DTO
 */
@Getter
@Setter
public class ExceptionDto {
    private Date timeStamp;
    private String message;
    private String details;

    public ExceptionDto(Date timeStamp, String message, String details) {
        this.timeStamp = timeStamp;
        this.message = message;
        this.details = details;
    }
}
