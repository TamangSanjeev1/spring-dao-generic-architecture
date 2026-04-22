package spring.generic.architecture.dao;

import org.springframework.stereotype.Repository;
import spring.generic.architecture.dao.generic.GenericCrudRepositoryImpl;
import spring.generic.architecture.entity.UserEntity;

import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Custom User Repository that inherits CRUD functionalities from Generic Repository
 */
@Repository
public class UserRepositoryImpl extends GenericCrudRepositoryImpl<UserEntity, Long> implements IUserRepository {
    public UserRepositoryImpl() {
        super(UserEntity.class);
    }

    @Override
    public List<UserEntity> findUserByAge(Long age) {
        String hql = "FROM UserEntity u WHERE u.age = :age";

        return entityManager
                .createQuery(hql, UserEntity.class)
                .setParameter("age", age)
                .getResultList();
    }
}
