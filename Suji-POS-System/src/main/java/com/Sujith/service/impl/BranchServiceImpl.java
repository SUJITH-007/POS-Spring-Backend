package com.Sujith.service.impl;

import com.Sujith.exceptions.UserException;
import com.Sujith.mapper.BranchMapper;
import com.Sujith.model.Branch;
import com.Sujith.model.Store;
import com.Sujith.model.User;
import com.Sujith.payload.dto.BranchDTO;
import com.Sujith.repository.BranchRepository;
import com.Sujith.repository.StoreRepository;
import com.Sujith.repository.UserRepository;
import com.Sujith.service.BranchService;
import com.Sujith.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class BranchServiceImpl implements BranchService {

    private final BranchRepository branchRepository;
    private final StoreRepository storeRepository;
    private final UserService userService;


    @Override
    public BranchDTO createBranch(BranchDTO branchDTO) throws UserException {
        User currentUser = userService.getCurrentUser();
        Store store=storeRepository.findByStoreAdminId(currentUser.getId());

        Branch branch= BranchMapper.toEntity(branchDTO,store);
        Branch savedBranch=branchRepository.save(branch);
        return BranchMapper.toDTO(savedBranch);
    }

    @Override
    public BranchDTO updateBranch(Long id, BranchDTO branchDTO) throws Exception {
        Branch exiting=branchRepository.findById(id).orElseThrow(
                ()->new Exception("Branch not exist...")
        );
        exiting.setName(branchDTO.getName());
        exiting.setWorkingDays(branchDTO.getWorkingDays());
        exiting.setEmail(branchDTO.getEmail());
        exiting.setPhone(branchDTO.getPhone());
        exiting.setAddress(branchDTO.getAddress());
        exiting.setOpeningTime(branchDTO.getOpeningTime());
        exiting.setClosingTime(branchDTO.getClosingTime());
        exiting.setUpdatedAt(LocalDateTime.now());

        Branch updatedBranch=branchRepository.save(exiting);
        return BranchMapper.toDTO(updatedBranch);
    }

    @Override
    public void deleteBranch(Long id) throws Exception {
        Branch exiting=branchRepository.findById(id).orElseThrow(
                ()->new Exception("Branch not exist...")
        );
        branchRepository.delete(exiting);
    }

    @Override
    public List<BranchDTO> getAllBranchesByStoreId(Long storeId) {
        List<Branch> branches= branchRepository.findByStoreId(storeId);
        return branches.stream().map(BranchMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    public BranchDTO getBranchById(Long id) throws Exception {
        Branch exiting=branchRepository.findById(id).orElseThrow(
                ()->new Exception("Branch not exist...")
        );
        return BranchMapper.toDTO(exiting);
    }
}
