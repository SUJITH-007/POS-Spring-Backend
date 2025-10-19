package com.Sujith.mapper;

import com.Sujith.model.Branch;
import com.Sujith.model.Store;
import com.Sujith.model.User;
import com.Sujith.payload.dto.UserDto;

public class UserMapper {
    public static UserDto toDTO(User savedUser) {
        UserDto userDto = new UserDto();
        userDto.setId(savedUser.getId());
        userDto.setFullname(savedUser.getFullname());
        userDto.setEmail(savedUser.getEmail());
        userDto.setRole(savedUser.getRole());
        userDto.setCreatedAt(savedUser.getCreatedAt());
        userDto.setUpdatedAt(savedUser.getUpdatedAt());
        userDto.setLastLogin(savedUser.getLastLogin());
        userDto.setPhone(savedUser.getPhone());
        userDto.setBranchId(savedUser.getBranch() != null ? savedUser.getBranch().getId() : null);
        userDto.setStoreId(savedUser.getStore() != null ? savedUser.getStore().getId() : null);

        return userDto;
    }

    public static User toEntity(UserDto userDto) {
        User createdUser=new User();
        createdUser.setId(userDto.getId());
        createdUser.setEmail(userDto.getEmail());
        createdUser.setFullname(userDto.getFullname());
        createdUser.setRole(userDto.getRole());
        createdUser.setCreatedAt(userDto.getCreatedAt());
        createdUser.setUpdatedAt(userDto.getUpdatedAt());
        createdUser.setLastLogin(userDto.getLastLogin());
        createdUser.setPhone(userDto.getPhone());
        createdUser.setPhone(userDto.getPhone());
        createdUser.setPassword(userDto.getPassword());
//        createdUser.setBranch(branch);
//        createdUser.setStore(store);



        return createdUser;

    }

}
//new added
//        if (userDto.getBranchId() != null) {
//            Branch branch = new Branch();
//            branch.setId(userDto.getBranchId());
//            createdUser.setBranch(branch);
//        }
//
//        if (userDto.getStoreId() != null) {
//            Store store = new Store();
//            store.setId(userDto.getStoreId());
//            createdUser.setStore(store);
//        }