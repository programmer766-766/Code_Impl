package com.code.task.service;

import com.code.task.entity.UserEntity;
import com.code.task.entity.UserRegDto;
import com.code.task.entity.UserResponseDto;
import com.code.task.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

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

   @Autowired
   private EmailSend email;

    public String register(String name,int age){
        String reg="Register done";
        System.out.println("Register:"+Thread.currentThread().getName());
       email.sendAnEmail();
        return reg;

    }
}

@Service
class EmailSend{
    @Async(value = "email")
    public CompletableFuture<String> sendAnEmail(){
        try{
            Thread.sleep(3000);
            System.out.println("Email:"+Thread.currentThread().getName());
            return CompletableFuture.completedFuture("Email sent..");

            //return "Email sent";
        }
        catch (InterruptedException e){
            return CompletableFuture.failedFuture(new RuntimeException(e.getMessage()));

        }
    }
}
