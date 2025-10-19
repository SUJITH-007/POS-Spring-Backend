package com.Sujith.service;

import com.Sujith.exceptions.UserException;
import com.Sujith.payload.dto.UserDto;
import com.Sujith.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse signup(UserDto userDto) throws UserException;
    AuthResponse login(UserDto userDto) throws UserException;
}
