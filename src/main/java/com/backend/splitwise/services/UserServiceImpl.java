package com.backend.splitwise.services;

import com.backend.splitwise.exceptions.UserAlreadyPresentException;
import com.backend.splitwise.models.User;
import com.backend.splitwise.repos.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
    private UserRepository userRepository; //dependency inject

    @Autowired
    public UserServiceImpl(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    @Override
    public User signupUser(String name, String phoneNumber, String password) throws UserAlreadyPresentException {
        if(userRepository.findByPhoneNumber(phoneNumber) != null){
            throw new UserAlreadyPresentException("User is already present in DB");
        }

        BCryptPasswordEncoder bCryptPasswordEncoder = new BCryptPasswordEncoder();
        String encodedPassword = bCryptPasswordEncoder.encode(password); //password is encoded
        User user = new User();
        user.setPassword(encodedPassword);
        user.setName(name);
        user.setPhoneNumber(phoneNumber);


        return userRepository.save(user);
    }
}
