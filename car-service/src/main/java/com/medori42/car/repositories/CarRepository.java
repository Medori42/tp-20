package com.medori42.car.repositories;

import com.medori42.car.entities.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Car entity.
 */
@Repository
public interface CarRepository extends JpaRepository<Car, Long> {
}
