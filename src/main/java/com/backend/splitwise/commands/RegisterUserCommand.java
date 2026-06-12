package com.backend.splitwise.commands;

import com.backend.splitwise.controllers.UserController;
import com.backend.splitwise.dtos.SignupRequestDto;
import com.backend.splitwise.dtos.SignupResponseDto;
import com.backend.splitwise.exceptions.InvalidCommandException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class RegisterUserCommand implements Command{

    private UserController userController;

    @Autowired
    public RegisterUserCommand(UserController userController) {
        this.userController = userController;
        CommandRegistry.getInstance().register("Register", this);
    }

    @Override
    public void execute(String command) throws Exception {

        //validate the command
        String[] commandArr = command.split(" ");
        if(commandArr.length != 4){
            throw new InvalidCommandException("Register user command needs 4 params");
        }
        if(!commandArr[0].equals("Register")){
            throw new InvalidCommandException("Register keyword is missing in the command");
        }
        //Add more validations for email, phone and password
        //if the command is valid, then we go for the execution

        SignupRequestDto requestDto = new SignupRequestDto();
        requestDto.setName(commandArr[1]);
        requestDto.setPhoneNumber(commandArr[2]);
        requestDto.setPassword(commandArr[3]);

        SignupResponseDto signupResponseDto = this.userController.signUp(requestDto);
        System.out.println("User registered status: "+ signupResponseDto.getResponseStatus());
        System.out.println("UserId: "+ signupResponseDto.getUserId());


    }
}
