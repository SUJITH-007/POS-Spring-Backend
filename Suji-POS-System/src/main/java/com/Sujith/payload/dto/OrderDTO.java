package com.Sujith.payload.dto;

import com.Sujith.domain.PaymentType;
import com.Sujith.model.Branch;
import com.Sujith.model.Customer;
import com.Sujith.model.OrderItem;
import com.Sujith.model.User;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderDTO {
    private Long id;

    private Double totalAmount;

    private LocalDateTime createdAt;

    private Long branchId;
    private Long customerId;

    private BranchDTO branch;

    private UserDto cashier;

    private Customer customer;

    private PaymentType paymentType;

    private List<OrderItemDTO> items;
}
