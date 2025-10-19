package com.Sujith.service.impl;

import com.Sujith.mapper.RefundMapper;
import com.Sujith.model.Branch;
import com.Sujith.model.Order;
import com.Sujith.model.Refund;
import com.Sujith.model.User;
import com.Sujith.payload.dto.RefundDTO;
import com.Sujith.repository.OrderRepository;
import com.Sujith.repository.RefundRepository;
import com.Sujith.service.RefundService;
import com.Sujith.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RefundServiceImpl implements RefundService {

    private final UserService userService;
    private final OrderRepository orderRepository;
    private final RefundRepository refundRepository;


    @Override
    public RefundDTO createRefund(RefundDTO refund) throws Exception {
        User cashier=userService.getCurrentUser();
        Order order=orderRepository.findById(refund.getOrderId()).orElseThrow(
                ()-> new Exception("Order Not Found")
        );
        Branch branch=order.getBranch();
        Refund createdRefund= Refund.builder()
                .order(order)
                .cashier(cashier)
                .branch(branch)
                .reason(refund.getReason())
                .amount(refund.getAmount())
                .createdAt(refund.getCreatedAt())
                .build();
        Refund savedRefund= refundRepository.save(createdRefund);
        return RefundMapper.toDto(savedRefund);
    }

    @Override
    public List<RefundDTO> getAllRefunds() throws Exception {
        return refundRepository.findAll().stream().map(
                RefundMapper::toDto).collect(Collectors.toList()
        );
    }

    @Override
    public List<RefundDTO> getRefundByCashier(Long cashierId) throws Exception {
        return refundRepository.findByCashierId(cashierId)
                .stream().map(
                        RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDTO> getRefundByShiftReport(Long shiftReportId) throws Exception {
        return refundRepository.findByShiftReportId(shiftReportId)
                .stream().map(
                        RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDTO> getRefundByCashierAndDateRange(Long cashierId,
                                                          LocalDateTime startDate,
                                                          LocalDateTime endDate) throws Exception {
        return refundRepository.findByCashierIdAndCreatedAtBetween(cashierId,startDate,endDate)
                .stream().map(
                        RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public List<RefundDTO> getRefundByBranch(Long branchId) throws Exception {
        return refundRepository.findByBranchId(branchId)
                .stream().map(
                        RefundMapper::toDto).collect(Collectors.toList());
    }

    @Override
    public RefundDTO getRefundById(Long refundId) throws Exception {
        return refundRepository.findById(refundId)
                .map(RefundMapper::toDto).orElseThrow(
                        ()-> new Exception("Refund not found")
                );
    }

    @Override
    public void deleteRefund(Long refundId) throws Exception {
        this.getRefundById(refundId);
        refundRepository.deleteById(refundId);
    }
}
