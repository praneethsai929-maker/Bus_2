package com.project.bus_2.controllers;

import com.project.bus_2.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    @Autowired private BusRepository busRepository;
    @Autowired private BusRouteRepository busRouteRepository;
    @Autowired private BusScheduleRepository busScheduleRepository;
    @Autowired private ReservationRepository reservationRepository;

    @GetMapping("/stats")
    public Map<String, Object> stats() {
        var reservations = reservationRepository.findAll();
        double revenue = reservations.stream()
                .filter(r -> r.getTotalPrice() != null)
                .mapToInt(r -> r.getTotalPrice()).sum();

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("totalBuses", busRepository.count());
        result.put("totalRoutes", busRouteRepository.count());
        result.put("totalSchedules", busScheduleRepository.count());
        result.put("totalReservations", reservations.size());
        result.put("totalRevenue", revenue);
        return result;
    }
}