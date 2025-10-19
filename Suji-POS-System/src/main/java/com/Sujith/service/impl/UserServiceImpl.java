package com.Sujith.service.impl;

import com.Sujith.configuration.JwtProvider;
import com.Sujith.exceptions.UserException;
import com.Sujith.mapper.UserMapper;
import com.Sujith.model.Branch;
import com.Sujith.model.Store;
import com.Sujith.model.User;
import com.Sujith.payload.dto.UserDto;
import com.Sujith.repository.BranchRepository;
import com.Sujith.repository.StoreRepository;
import com.Sujith.repository.UserRepository;
import com.Sujith.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {


    private final UserRepository userRepository;
    private final JwtProvider jwtProvider;
    private final BranchRepository branchRepository;
    private final StoreRepository storeRepository;



    @Override
    public User getUserFromJwtToken(String token) throws UserException {
        String email = jwtProvider.getEmailFromToken(token);
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UserException("Invalid token");
        }
        return user;
    }

    @Override
    public User getCurrentUser() throws UserException {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UserException("User not found");
        }
        return user;
    }

    @Override
    public User getUserByEmail(String email) throws UserException {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            throw new UserException("User not found");
        }
        return user;
    }

    @Override
    public User getUserById(long id) throws UserException, Exception {
        return userRepository.findById(id).orElseThrow(
                () -> new Exception("User not found")
        );
    }

    @Override
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }
    //
    @Override
    public UserDto createUser(UserDto userDto) throws UserException {
        User user = new User();
        user.setFullname(userDto.getFullname());
        user.setEmail(userDto.getEmail());
        user.setRole(userDto.getRole());
        user.setPassword(userDto.getPassword());
        user.setPhone(userDto.getPhone());
        if (userDto.getBranchId() != null) {
            Branch branch = branchRepository.findById(userDto.getBranchId())
                    .orElseThrow(() -> new UserException("Branch not found"));
            user.setBranch(branch);
        }
        if (userDto.getStoreId() != null) {
            Store store = storeRepository.findById(userDto.getStoreId())
                    .orElseThrow(() -> new UserException("Store not found"));
            user.setStore(store);
        }
        User savedUser = userRepository.save(user);
        return UserMapper.toDTO(savedUser);
    }
}
