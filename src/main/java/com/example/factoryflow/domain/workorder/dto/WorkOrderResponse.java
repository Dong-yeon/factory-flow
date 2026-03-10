package com.example.factoryflow.domain.workorder.dto;

import com.example.factoryflow.domain.workorder.entity.WorkOrder;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record WorkOrderResponse(
        Long id,
        String workOrderNo,
        String itemCode,
        BigDecimal plannedQty,
        BigDecimal producedQty,
        String status,
        LocalDateTime startAt,
        LocalDateTime endAt
) {
    public static WorkOrderResponse from(WorkOrder workOrder) {
        return new WorkOrderResponse(
                workOrder.getId(),
                workOrder.getWorkOrderNo(),
                workOrder.getItemCode(),
                workOrder.getPlannedQty(),
                workOrder.getProducedQty(),
                workOrder.getStatus(),
                workOrder.getStartAt(),
                workOrder.getEndAt()
        );
    }
}
