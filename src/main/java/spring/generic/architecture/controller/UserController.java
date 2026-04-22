package spring.generic.architecture.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import spring.generic.architecture.constants.APIConstant;
import spring.generic.architecture.controller.generic.GenericBaseController;
import spring.generic.architecture.dto.UserDto;
import spring.generic.architecture.entity.UserEntity;
import spring.generic.architecture.exceptions.NotFoundExceptions;
import spring.generic.architecture.mapper.UserMapper;
import spring.generic.architecture.service.IUserService;

import java.util.List;

/**
 * Developer: Sanjeev Tamang
 * Custom User Controller Implementation that fully uses the generic controller which inherits all CRUD functionalities.
 */
@RestController
@RequestMapping(APIConstant.USER)
@Slf4j
public class UserController extends GenericBaseController<UserEntity, UserDto> {
    private IUserService userService;
    private UserMapper userMapper;
    public UserController(IUserService userService, UserMapper userMapper) {
        super(userService, userMapper);
        this.userService = userService;
        this.userMapper = userMapper;
    }

    @GetMapping(APIConstant.FINDBYAGE)
    public ResponseEntity<List<UserDto>> findByAge(@PathVariable("age") Long age) {
        if (age == null){
            throw new NotFoundExceptions("age: " + age);
        }
        return new ResponseEntity<>(this.userMapper.mapToDto(this.userService.findByAge(age)), HttpStatus.OK);
    }
}