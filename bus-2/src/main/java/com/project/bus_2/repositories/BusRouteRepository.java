package com.project.bus_2.repositories;

import com.project.bus_2.entities.BusRoute;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusRouteRepository extends JpaRepository<BusRoute,Long> {
}