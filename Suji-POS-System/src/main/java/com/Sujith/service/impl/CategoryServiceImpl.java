package com.Sujith.service.impl;

import com.Sujith.domain.userRole;
import com.Sujith.exceptions.UserException;
import com.Sujith.mapper.CategoryMapper;
import com.Sujith.model.Category;
import com.Sujith.model.Store;
import com.Sujith.model.User;
import com.Sujith.payload.dto.CategoryDTO;
import com.Sujith.repository.CategoryRepository;
import com.Sujith.repository.StoreRepository;
import com.Sujith.service.CategoryService;
import com.Sujith.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {
    private final CategoryRepository categoryRepository;
    private final UserService userService;
    private final StoreRepository storeRepository;
    @Override
    public CategoryDTO createCategory(CategoryDTO dto) throws Exception {
        User user =userService.getCurrentUser();

        Store store =storeRepository.findById(dto.getStoreId()).orElseThrow(
                ()-> new UserException("Store not found")
        );

        Category category =Category.builder()
                .store(store)
                .name(dto.getName())
                .build();
        checkAuthority(user, category.getStore());
        return CategoryMapper.toDTO(categoryRepository.save(category));
    }

    @Override
    public List<CategoryDTO> getCategoriesByStore(Long storeId) {
        List<Category> categories =categoryRepository.findByStoreId(storeId);
        return categories.stream()
                .map(
                        CategoryMapper::toDTO
                ).collect(Collectors.toList());
    }

    @Override
    public CategoryDTO updateCategory(Long id, CategoryDTO dto) throws Exception {
        Category category = categoryRepository.findById(id).orElseThrow(
                ()->new Exception("Category not exist")
        );
        User user =userService.getCurrentUser();
        category.setName(dto.getName());
        checkAuthority(user, category.getStore());
        return CategoryMapper.toDTO(categoryRepository.save(category));
    }

    @Override
    public void deleteCategory(Long id) throws Exception {

        Category category = categoryRepository.findById(id).orElseThrow(
                ()->new Exception("Category not exist")
        );
        User user =userService.getCurrentUser();
        checkAuthority(user, category.getStore());
        categoryRepository.delete(category);
    }

    private void checkAuthority(User user, Store store) throws Exception {
        boolean isAdmin = user.getRole().equals(userRole.ROLE_STORE_ADMIN);
        boolean isManager = user.getRole().equals(userRole.ROLE_STORE_MANAGER);
        boolean isSameStore = user.equals(store.getStoreAdmin());

        if (!(isAdmin && isSameStore)&& !isManager) {
            throw new Exception("You do not have the permission to manage this category");
        }
    }
}
