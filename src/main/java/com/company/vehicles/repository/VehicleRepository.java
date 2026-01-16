package com.company.vehicles.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.company.vehicles.entity.Vehicle;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {
    
    Optional<Vehicle> findByModel(String model);

    List<Vehicle> findByDeletedAndPriceGreaterThanAndStockLessThan(String deleted, Double price, Integer stock);

    List<Vehicle> findByDeleted(String deleted);

}
