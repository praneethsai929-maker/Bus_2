package com.project.bus_2.services;

import com.project.bus_2.entities.Reservation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired(required = false)
    private JavaMailSender mailSender;

    public void sendConfirmation(Reservation reservation) {
        if (mailSender == null || reservation.getCustomer().getEmail() == null) return;
        SimpleMailMessage msg = new SimpleMailMessage();
        msg.setTo(reservation.getCustomer().getEmail());
        msg.setSubject("Bus_2 — Reservation Confirmed #" + reservation.getReservationId());
        msg.setText("""
                Hi %s,

                Your reservation is CONFIRMED!
                  Route      : %s → %s
                  Date       : %s
                  Seats      : %s
                  Total Paid : %d
                """.formatted(
                reservation.getCustomer().getCustomerName(),
                reservation.getBusSchedule().getBusRoute().getCityFrom(),
                reservation.getBusSchedule().getBusRoute().getCityTo(),
                reservation.getDepartureDate(),
                reservation.getSeatNumbers(),
                reservation.getTotalPrice()));
        mailSender.send(msg);
    }
}