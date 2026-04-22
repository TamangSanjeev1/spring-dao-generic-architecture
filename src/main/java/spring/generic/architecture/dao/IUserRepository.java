package spring.generic.architecture.dao;

import spring.generic.architecture.dao.generic.IGenericCrudRepository;
import spring.generic.architecture.entity.UserEntity;

import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Custom User Repository that inherits CRUD functionalities from Generic Repository
 */
public interface IUserRepository extends IGenericCrudRepository<UserEntity, Long> {
    List<UserEntity> findUserByAge(Long age);
}