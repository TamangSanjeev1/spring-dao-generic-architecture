package spring.generic.architecture.entity.generic;

import jakarta.persistence.*;
import lombok.*;
import spring.generic.architecture.constants.DBConstantsEnum;

import java.io.Serializable;
import java.util.Date;

/**
 * Developer: Sanjeev Tamang
 * Generic Base entity which includes all generic attributes for every table.
 */
@MappedSuperclass
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class BaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", unique = true)
    private Long id;

    @Column(name = "name", columnDefinition = "nvarchar(255)")
    private String name;

    @Column(name = "created_date")
    private Date createdDate = new Date();

    @Column(name = "created_by", columnDefinition = "nvarchar(255)")
    private String createdBy;

    @Column(name = "status")
    private String status = DBConstantsEnum.ACTIVE.getStatus();

    @Column(name = "updated_by", columnDefinition = "nvarchar(255)")
    private String updatedBy;

    @Column(name = "updater_name", columnDefinition = "nvarchar(255)")
    private String updaterName;

    @Column(name = "updated_date")
    private Date updatedDate = new Date();

    @Column(name = "creator_name", columnDefinition = "nvarchar(255)")
    private String creatorName;
}
