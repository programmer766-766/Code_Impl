package com.code.task.service;

import com.code.task.entity.UserEntity;
import com.code.task.entity.UserRegDto;
import com.code.task.entity.UserResponseDto;
import com.code.task.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private  UserRepository userRepository;

    private static final Logger logger= LoggerFactory.getLogger(UserService.class);


    public UserResponseDto addUser(UserRegDto userRegDto){
        if (userRepository.existsByUsername(userRegDto.getUsername())){
            logger.error("User already exists");
            throw new RuntimeException("User already exists") ;
        }
        UserEntity user=new UserEntity();
        user.setUsername(userRegDto.getUsername());
        user.setEmail(userRegDto.getEmail());
        user.setPhone(userRegDto.getPhone());
        user.setPassword(userRegDto.getPassword());

        userRepository.save(user);

        return new UserResponseDto(userRegDto.getUsername(),userRegDto.getEmail(),userRegDto.getPhone());
    }

    public UserResponseDto getUserByUsername(String username){
        UserEntity user = userRepository.findByUsername(username);
        UserResponseDto userResponse=new UserResponseDto(user.getUsername(),user.getEmail(),user.getPhone());
        return userResponse;
    }
}
