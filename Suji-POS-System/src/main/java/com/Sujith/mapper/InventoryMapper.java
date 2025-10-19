package com.Sujith.mapper;

import com.Sujith.model.Branch;
import com.Sujith.model.Inventory;
import com.Sujith.model.Product;
import com.Sujith.payload.dto.InventoryDTO;

public class InventoryMapper {
    public  static InventoryDTO toDto(Inventory inventory){
        return InventoryDTO.builder()
                .id(inventory.getId())
                .branchId(inventory.getBranch().getId())
                .productId(inventory.getProduct().getId())
                .product(ProductMapper.toDTO(inventory.getProduct()))
                .quantity(inventory.getQuantity())
                .build();
    }
    public static Inventory toEntity(InventoryDTO inventoryDTO,
                                     Branch branch,
                                     Product product){
        return Inventory.builder()
                .branch(branch)
                .product(product)
                .quantity(inventoryDTO.getQuantity())
                .build();
    }
}
