package com.Sujith.payload.dto;

import com.Sujith.model.Branch;
import com.Sujith.model.Product;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class InventoryDTO {
    Long id;

    private BranchDTO branch;
    private  Long branchId;
    private Long productId;

    private ProductDTO product;

    private  Integer quantity;

    private LocalDateTime lastUpdate;
}
