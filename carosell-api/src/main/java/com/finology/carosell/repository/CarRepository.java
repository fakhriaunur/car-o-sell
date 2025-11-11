package com.finology.carosell.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.finology.carosell.model.Car;
import com.finology.carosell.model.CarType;

/**
 * Spring Data JPA Repository for Car entities.
 *
 * Updated to support finding cars by type.
 */
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
    List<Car> findByType(CarType type);
}
