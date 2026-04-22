package spring.generic.architecture.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import spring.generic.architecture.dto.generic.BaseDto;

import java.util.Date;

/**
 * Developer: Sanjeev Tamang
 * User Dto that has user attributes
 */
@Getter
@Setter
@NoArgsConstructor
public class UserDto extends BaseDto {
    private Integer age;

    @Builder
    public UserDto(String name, Date createdDate, String status, Long pageSize, String resourceLink, String createdBy, String creatorName, String updatedDate, String updaterName, Long id, Integer age) {
        super(name, createdDate, status, pageSize, resourceLink, createdBy, creatorName, updatedDate, updaterName, id);
        this.age = age;
    }
}
