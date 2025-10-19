package com.Sujith.service;

import com.Sujith.domain.userRole;
import com.Sujith.model.User;
import com.Sujith.payload.dto.UserDto;

import java.util.List;

public interface EmployeeService {

    UserDto createStoreEmployee(UserDto employee, Long storeId)throws Exception;
    UserDto createBranchEmployee(UserDto employee, Long branchId)throws Exception;
    User updateEmployee(Long employeeId, UserDto employeeDetails) throws Exception;
    void deleteEmployee(Long employeeId) throws Exception;
    List<UserDto> findStoreEmployee(Long storeId, userRole role) throws Exception;
    List<UserDto> findBranchEmployee(Long branchId, userRole role) throws Exception;

}
