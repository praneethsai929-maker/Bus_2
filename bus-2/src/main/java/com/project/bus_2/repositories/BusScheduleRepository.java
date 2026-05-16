package com.project.bus_2.repositories;

import com.project.bus_2.entities.BusSchedule;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BusScheduleRepository extends JpaRepository<BusSchedule,Long> {
}