package com.backend.splitwise.services;

import com.backend.splitwise.exceptions.UserAlreadyPresentException;
import com.backend.splitwise.models.User;

public interface UserService {
    User signupUser(String name, String phoneNumber, String password) throws UserAlreadyPresentException;

}
