package com.Sujith.payload.dto;

import com.Sujith.domain.PaymentType;
import com.Sujith.model.Branch;
import com.Sujith.model.Order;
import com.Sujith.model.ShiftReport;
import com.Sujith.model.User;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class RefundDTO {

    private Long id;


    private OrderDTO order;
    private Long orderId;

    private String reason;

    private Double amount;

   // private ShiftReport shiftReport;
    private Long shiftReportId;

    private UserDto cashier;
    private String cashierName;

    private BranchDTO branch;
    private Long branchId;

    private PaymentType paymentType;

    private LocalDateTime createdAt;
}
