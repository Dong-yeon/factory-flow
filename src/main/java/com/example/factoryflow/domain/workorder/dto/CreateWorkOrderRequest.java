package com.example.factoryflow.domain.workorder.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateWorkOrderRequest(
        @NotBlank String workOrderNo,
        @NotBlank String itemCode,
        @NotNull BigDecimal plannedQty,
        BigDecimal producedQty,
        @NotBlank String status,
        LocalDateTime startAt,
        LocalDateTime endAt
) {
}
