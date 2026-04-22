package spring.generic.architecture.dto.generic;

import lombok.Getter;
import lombok.Setter;

/**
 * Developer: Sanjeev Tamang
 * Generic Response DTO
 */
@Getter
@Setter
public class ResponseDto {
    private String message;

    private Object object;
    private Object list;
    private boolean status;

    private long totalElements;
    private int totalPages;

    public ResponseDto(String message) {
        this.message = message;
    }

    public ResponseDto(String message, Object object, boolean status){
        this.object = object;
        this.message = message;
        this.status = status;
    }

    public ResponseDto(String message, Object list){
        this.message = message;
        this.list = list;
    }

    public ResponseDto(String message, Object list, long totalElements){
        this.message = message;
        this.list = list;
        this.totalElements = totalElements;
    }

    public ResponseDto(String message, Object list, long totalElements, int totalPages){
        this.message = message;
        this.list = list;
        this.totalElements = totalElements;
        this.totalPages = totalPages;
    }
}
