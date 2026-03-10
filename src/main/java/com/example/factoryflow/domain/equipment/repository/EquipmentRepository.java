package com.example.factoryflow.domain.equipment.repository;

import com.example.factoryflow.domain.equipment.entity.Equipment;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {

    Optional<Equipment> findByEquipmentCode(String equipmentCode);
}
