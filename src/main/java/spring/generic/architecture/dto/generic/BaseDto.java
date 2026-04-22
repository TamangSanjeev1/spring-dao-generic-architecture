package spring.generic.architecture.dto.generic;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;

/**
 * Developer: Sanjeev Tamang
 * Generic DTO that includes all general attributes.
 */
@Getter
@Setter
@NoArgsConstructor
public class BaseDto extends CommonBaseDto {
    private Long id;
    public BaseDto(String name, Date createdDate, String status, Long pageSize, String resourceLink, String createdBy, String creatorName, String updatedDate, String updaterName, Long id) {
        super(name, createdDate, status, pageSize, resourceLink, createdBy, creatorName, updatedDate, updaterName);
        this.id = id;
    }
}
