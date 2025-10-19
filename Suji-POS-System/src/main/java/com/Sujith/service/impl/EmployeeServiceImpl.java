package com.Sujith.service.impl;

import com.Sujith.domain.userRole;
import com.Sujith.mapper.UserMapper;
import com.Sujith.model.Branch;
import com.Sujith.model.Store;
import com.Sujith.model.User;
import com.Sujith.payload.dto.UserDto;
import com.Sujith.repository.BranchRepository;
import com.Sujith.repository.StoreRepository;
import com.Sujith.repository.UserRepository;
import com.Sujith.service.EmployeeService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {
    private final UserRepository userRepository;
    private final StoreRepository storeRepository;
    private final BranchRepository branchRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDto createStoreEmployee(UserDto employee, Long storeId) throws Exception {
        Store store=storeRepository.findById(storeId).orElseThrow(
                ()-> new Exception("Store not found")
        );
        Branch branch=null;

        if(employee.getRole()==userRole.ROLE_BRANCH_MANAGER){
            if(employee.getBranchId()==null){
                throw new Exception("Branch id is required to create branch manager...");
            }
            branch=branchRepository.findById(employee.getBranchId()).orElseThrow(
                    ()-> new Exception("Branch not found")
            );
        }
        User user= UserMapper.toEntity(employee);
        user.setStore(store);
        user.setBranch(branch);
        user.setPassword(passwordEncoder.encode(employee.getPassword()));
        User savedEmployee=userRepository.save(user);
        if(employee.getRole()==userRole.ROLE_BRANCH_MANAGER && branch!=null){
            branch.setManager(savedEmployee);
            branchRepository.save(branch);
        }
        return UserMapper.toDTO(savedEmployee);
    }

    @Override
    public UserDto createBranchEmployee(UserDto employee, Long branchId) throws Exception {

        Branch branch=branchRepository.findById(branchId).orElseThrow(
                ()-> new Exception("Branch not found")
        );
        if (employee.getRole()==userRole.ROLE_BRANCH_CASHIER ||
                employee.getRole()==userRole.ROLE_BRANCH_MANAGER){

            User user=UserMapper.toEntity(employee);
            user.setBranch(branch);
            //user.setStore(branch.getStore());
            user.setPassword(passwordEncoder.encode(employee.getPassword()));
            return UserMapper.toDTO(userRepository.save(user));
        }
        throw new Exception("Branch role not supported");
    }

    @Override
    public User updateEmployee(Long employeeId, UserDto employeeDetails) throws Exception {

        User existingEmployee=userRepository.findById(employeeId).orElseThrow(
                ()-> new Exception("Employee not exist with the given id ")
        );

        Branch branch=branchRepository.findById(employeeDetails.getBranchId()).orElseThrow(
                ()->new Exception("Branch not found")
        );
        existingEmployee.setEmail(employeeDetails.getEmail());
        existingEmployee.setFullname(employeeDetails.getFullname());
        existingEmployee.setPassword(employeeDetails.getPassword());
        existingEmployee.setRole(employeeDetails.getRole());
        existingEmployee.setBranch(branch);
        return userRepository.save(existingEmployee);
    }

    @Override
    public void deleteEmployee(Long employeeId) throws Exception {
        User employee=userRepository.findById(employeeId).orElseThrow(
                ()-> new Exception("Employee not found")
        );
        userRepository.delete(employee);
    }

    @Override
    public List<UserDto> findStoreEmployee(Long storeId, userRole role) throws Exception {
        Store store=storeRepository.findById(storeId).orElseThrow(
                ()-> new Exception("Store not found")
        );

        return userRepository.findByStore(store).stream()
                .filter(user ->
                        role==null || user.getRole()==role)
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserDto> findBranchEmployee(Long branchId, userRole role) throws Exception {
        Branch branch=branchRepository.findById(branchId).orElseThrow(
                ()-> new Exception("Branch not found")
        );
        return userRepository.findByBranchId(branchId)
                .stream().filter(
                        user -> role==null||user.getRole()==role
                )
                .map(UserMapper::toDTO)
                .collect(Collectors.toList());
    }
}

