package spring.generic.architecture.service;

import spring.generic.architecture.entity.UserEntity;
import spring.generic.architecture.service.generic.IGenericBaseService;

import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Custom User service that inherits CRUD functionalities from Generic service
 */
public interface IUserService extends IGenericBaseService<UserEntity, Long> {
    List<UserEntity> findByAge(Long age);
}
