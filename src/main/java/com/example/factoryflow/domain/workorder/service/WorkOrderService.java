package com.example.factoryflow.domain.workorder.service;

import com.example.factoryflow.domain.workorder.dto.CreateWorkOrderRequest;
import com.example.factoryflow.domain.workorder.dto.UpdateWorkOrderStatusRequest;
import com.example.factoryflow.domain.workorder.dto.WorkOrderResponse;
import com.example.factoryflow.domain.workorder.entity.WorkOrder;
import com.example.factoryflow.domain.workorder.repository.WorkOrderRepository;
import java.math.BigDecimal;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class WorkOrderService {

    private final WorkOrderRepository workOrderRepository;

    @Transactional
    public WorkOrderResponse create(CreateWorkOrderRequest request) {
        workOrderRepository.findByWorkOrderNo(request.workOrderNo())
                .ifPresent(workOrder -> {
                    throw new ResponseStatusException(
                            HttpStatus.CONFLICT,
                            "Work order already exists: " + request.workOrderNo()
                    );
                });

        WorkOrder workOrder = WorkOrder.builder()
                .workOrderNo(request.workOrderNo())
                .itemCode(request.itemCode())
                .plannedQty(request.plannedQty())
                .producedQty(defaultProducedQty(request.producedQty()))
                .status(request.status())
                .startAt(request.startAt())
                .endAt(request.endAt())
                .build();

        return WorkOrderResponse.from(workOrderRepository.save(workOrder));
    }

    public List<WorkOrderResponse> findAll() {
        return workOrderRepository.findAll().stream()
                .map(WorkOrderResponse::from)
                .toList();
    }

    public WorkOrderResponse findById(Long id) {
        return WorkOrderResponse.from(getWorkOrder(id));
    }

    @Transactional
    public WorkOrderResponse updateStatus(Long id, UpdateWorkOrderStatusRequest request) {
        WorkOrder workOrder = getWorkOrder(id);
        workOrder.setStatus(request.status());
        return WorkOrderResponse.from(workOrder);
    }

    private WorkOrder getWorkOrder(Long id) {
        return workOrderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Work order not found: " + id
                ));
    }

    private BigDecimal defaultProducedQty(BigDecimal producedQty) {
        return producedQty != null ? producedQty : BigDecimal.ZERO;
    }
}
