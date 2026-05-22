package com.project.bus_2.repositories;

import com.project.bus_2.entities.BusSchedule;
import com.project.bus_2.entities.Customer;
import com.project.bus_2.entities.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReservationRepository extends JpaRepository<Reservation,Long> {

    Optional<List<Reservation>> findByCustomer(Customer customer);

    Optional<List<Reservation>> findByBusScheduleAndDepartureDate(BusSchedule busSchedule, String departureDate );

}