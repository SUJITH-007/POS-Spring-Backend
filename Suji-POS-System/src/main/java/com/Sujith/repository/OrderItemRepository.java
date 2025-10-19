package com.Sujith.repository;

import com.Sujith.model.OrderItem;
import com.Sujith.payload.dto.OrderItemDTO;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderItemRepository extends JpaRepository<OrderItem,Long> {
}
