package com.flowershop.backend.repository;

import com.flowershop.backend.entity.Location;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LocationRepository extends JpaRepository<Location, Long> {

    // Optional (filter by city)
    List<Location> findByCity(String city);
}