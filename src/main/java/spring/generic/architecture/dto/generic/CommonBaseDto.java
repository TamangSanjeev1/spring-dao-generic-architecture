package spring.generic.architecture.dto.generic;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import spring.generic.architecture.constants.DBConstantsEnum;

import java.io.Serializable;
import java.util.Date;

/**
 * Developer: Sanjeev Tamang
 * General DTO super class. Includes all the generic fields for all DTO.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CommonBaseDto implements Serializable {
    private String name;
    private Date createdDate = new Date();
    private String status = DBConstantsEnum.ACTIVE.getStatus();
    private Long pageSize;
    private String resourceLink;
    private String createdBy = "";
    private String creatorName = "";
    private String updatedDate;
    private String updaterName;
}
