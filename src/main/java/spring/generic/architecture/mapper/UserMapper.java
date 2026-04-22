package spring.generic.architecture.mapper;

import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;
import spring.generic.architecture.dto.UserDto;
import spring.generic.architecture.entity.UserEntity;
import spring.generic.architecture.mapper.generic.GenericBaseMapper;

/**
 * Developer: Sanjeev Tamang
 * Custom User mapper that inherits mapping functionalities from Generic mapper
 */
@Component
public class UserMapper extends GenericBaseMapper<UserEntity, UserDto> {
    public UserMapper(ModelMapper modelMapper) {
        super(modelMapper, UserEntity.class, UserDto.class);
    }
}

