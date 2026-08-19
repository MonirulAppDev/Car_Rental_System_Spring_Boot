package org.example.car_rental_management.repository;

import org.example.car_rental_management.entity.CarEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CarRepository extends JpaRepository<CarEntity, Long> {
    List<CarEntity> findByBrand(String brand);

    List<CarEntity> findByModel(String model);

    boolean existsByRegistrationNumber(String regNo);

    List<CarEntity> findByAvailability();
}
