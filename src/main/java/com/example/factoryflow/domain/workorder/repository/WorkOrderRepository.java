package com.example.factoryflow.domain.workorder.repository;

import com.example.factoryflow.domain.workorder.entity.WorkOrder;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {

    Optional<WorkOrder> findByWorkOrderNo(String workOrderNo);
}
