package com.Sujith.service;

import com.Sujith.exceptions.UserException;
import com.Sujith.model.User;
import com.Sujith.payload.dto.UserDto;

import java.util.List;

public interface UserService {

    User getUserFromJwtToken(String token) throws UserException;
    User getCurrentUser() throws UserException;
    User getUserByEmail(String email) throws UserException;
    User getUserById(long id) throws UserException, Exception;
    List<User> getAllUsers();
    UserDto createUser(UserDto userDto) throws UserException;
}
