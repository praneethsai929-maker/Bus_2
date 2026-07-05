package com.project.bus_2.controllers;

import com.project.bus_2.entities.Reservation;
import com.project.bus_2.models.ResponseModel;
import com.project.bus_2.services.ReservationService;
import com.project.bus_2.services.SeatLockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.client.authentication.OAuth2AuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservation")
public class ReservationController {
    @Autowired
    private ReservationService reservationService;


    @Autowired
    private SeatLockService seatLockService;

    @PostMapping("/lock")
    public ResponseModel<String> lockSeats(
            @RequestParam Long scheduleId, @RequestParam String departureDate,
            @RequestParam List<Integer> seatNumbers, OAuth2AuthenticationToken auth) {
        String email = auth.getPrincipal().getAttribute("email");
        seatLockService.lockSeats(scheduleId, departureDate, seatNumbers, email);
        return new ResponseModel<>(HttpStatus.OK.value(), "Seats locked", null);
    }

    @PostMapping("/add")
    public ResponseModel<Reservation> addReservation(@RequestBody Reservation reservation, OAuth2AuthenticationToken auth) {
        String email = auth.getPrincipal().getAttribute("email");
        final Reservation res = reservationService.addReservation(reservation, email);
        return new ResponseModel<>(HttpStatus.OK.value(), "Reservation Saved", res);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Reservation>> getAllReservation() {
        return ResponseEntity.ok(reservationService.getAllReservation());
    }

    @GetMapping("/query")
    public ResponseEntity<List<Reservation>> getReservationByScheduleAndDepartureDate(
            @RequestParam Long scheduleId,
            @RequestParam String departureDate
    ) {

        return ResponseEntity.ok(reservationService.getReservationByScheduleAndDepartureDate(scheduleId, departureDate));
    }
}