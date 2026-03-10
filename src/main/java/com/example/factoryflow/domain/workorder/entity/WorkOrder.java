package com.example.factoryflow.domain.workorder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "work_orders")
public class WorkOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String workOrderNo;

    @Column(nullable = false, length = 50)
    private String itemCode;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal plannedQty;

    @Column(nullable = false, precision = 19, scale = 4)
    private BigDecimal producedQty;

    @Column(nullable = false, length = 30)
    private String status;

    private LocalDateTime startAt;

    private LocalDateTime endAt;
}
