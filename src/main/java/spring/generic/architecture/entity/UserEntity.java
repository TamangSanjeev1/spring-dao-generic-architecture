package spring.generic.architecture.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import spring.generic.architecture.entity.generic.BaseEntity;

import java.util.Date;

/**
 * Developer: Sanjeev Tamang
 * Custom User Entity that inherits from Generic Base Entity
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_tbl")
public class UserEntity extends BaseEntity {
    @Column(name = "age")
    private Integer age;

    @Builder
    public UserEntity(Long id, String name, Date createdDate, String createdBy, String status, String updatedBy, String updaterName, Date updatedDate, String creatorName, Integer age) {
        super(id, name, createdDate, createdBy, status, updatedBy, updaterName, updatedDate, creatorName);
        this.age = age;
    }
}
