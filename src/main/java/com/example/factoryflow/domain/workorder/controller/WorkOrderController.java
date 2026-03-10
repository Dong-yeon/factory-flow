package com.example.factoryflow.domain.workorder.controller;

import com.example.factoryflow.domain.workorder.dto.CreateWorkOrderRequest;
import com.example.factoryflow.domain.workorder.dto.UpdateWorkOrderStatusRequest;
import com.example.factoryflow.domain.workorder.dto.WorkOrderResponse;
import com.example.factoryflow.domain.workorder.service.WorkOrderService;
import jakarta.validation.Valid;
import java.net.URI;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/work-orders")
public class WorkOrderController {

    private final WorkOrderService workOrderService;

    @PostMapping
    public ResponseEntity<WorkOrderResponse> create(@Valid @RequestBody CreateWorkOrderRequest request) {
        WorkOrderResponse response = workOrderService.create(request);
        return ResponseEntity
                .created(URI.create("/work-orders/" + response.id()))
                .body(response);
    }

    @GetMapping
    public ResponseEntity<List<WorkOrderResponse>> findAll() {
        return ResponseEntity.ok(workOrderService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkOrderResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(workOrderService.findById(id));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<WorkOrderResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateWorkOrderStatusRequest request
    ) {
        return ResponseEntity.ok(workOrderService.updateStatus(id, request));
    }
}
