package com.backend.splitwise.controllers;

import com.backend.splitwise.dtos.ResponseStatus;
import com.backend.splitwise.dtos.SignupRequestDto;
import com.backend.splitwise.dtos.SignupResponseDto;
import com.backend.splitwise.models.User;
import com.backend.splitwise.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

@Controller
public class UserController {

    private UserService userService; //userService dependency injected

    @Autowired
    public UserController(UserService userService){
        this.userService = userService;
    }


    public SignupResponseDto signUp(SignupRequestDto requestDto){
        SignupResponseDto responseDto = new SignupResponseDto();
        try{
            User user = this.userService.signupUser(requestDto.getName(), requestDto.getPhoneNumber(),requestDto.getPassword());
            responseDto.setUserId(user.getId());
            responseDto.setResponseStatus(ResponseStatus.SUCCESS);

        }catch(Exception e){
            responseDto.setResponseStatus(ResponseStatus.FAILURE);
        }
        return responseDto;
    }
}

