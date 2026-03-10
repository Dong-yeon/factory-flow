package com.example.factoryflow.domain.workorder.dto;

import jakarta.validation.constraints.NotBlank;

public record UpdateWorkOrderStatusRequest(@NotBlank String status) {
}
