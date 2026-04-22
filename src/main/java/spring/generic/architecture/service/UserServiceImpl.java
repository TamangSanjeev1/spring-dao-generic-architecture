package spring.generic.architecture.service;

import org.springframework.stereotype.Service;
import spring.generic.architecture.dao.IUserRepository;
import spring.generic.architecture.entity.UserEntity;
import spring.generic.architecture.service.generic.GenericBaseService;

import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Custom User service that inherits CRUD functionalities from Generic service
 */
@Service
public class UserServiceImpl extends GenericBaseService<UserEntity, Long> implements IUserService {
    IUserRepository userRepository;
    public UserServiceImpl(IUserRepository userRepository) {
        super(userRepository);
        this.userRepository = userRepository;
    }

    @Override
    public List<UserEntity> findByAge(Long age) {
        return userRepository.findUserByAge(age);
    }
}
