package com.Sujith.mapper;

import com.Sujith.model.Refund;
import com.Sujith.payload.dto.RefundDTO;

public class RefundMapper {

    public static RefundDTO toDto(Refund refund) {

        return RefundDTO.builder()
                .id(refund.getId())
                .orderId(refund.getOrder().getId())
                .reason(refund.getReason())
                .amount(refund.getAmount())
                .cashierName(refund.getCashier().getFullname())
                .branchId(refund.getBranch().getId())
                .shiftReportId(refund.getShiftReport()!=null?refund.getShiftReport().getId():null)
                .createdAt(refund.getCreatedAt())
                .build();
    }
}
