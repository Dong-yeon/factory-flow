package com.example.factoryflow.domain.lot.repository;

import com.example.factoryflow.domain.lot.entity.Lot;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LotRepository extends JpaRepository<Lot, Long> {

    Optional<Lot> findByLotNo(String lotNo);
}
