package com.project.bus_2.services;

import com.project.bus_2.entities.BusSchedule;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Service
public class FareCalculationService {

    public Integer calculate(BusSchedule schedule) {
        double fare = schedule.getTicketPrice() != null
                ? schedule.getTicketPrice()
                : schedule.getBusRoute().getBaseFare();

        String busType = schedule.getBus().getBusType();
        if (busType != null) {
            fare *= switch (busType.toLowerCase()) {
                case "ac" -> 1.30;
                case "sleeper" -> 1.20;
                case "express" -> 1.10;
                default -> 1.00;
            };
        }

        if (schedule.getScheduleDate() != null) {
            long daysAhead = ChronoUnit.DAYS.between(LocalDate.now(), schedule.getScheduleDate());
            if (daysAhead >= 7) fare *= 0.90;
            else if (daysAhead >= 3) fare *= 0.95;
        }

        if (isPeakHour(schedule.getDepartureTime())) fare *= 1.08;

        if (schedule.getDiscount() != null) fare -= schedule.getDiscount();
        if (schedule.getProcessingFee() != null) fare += schedule.getProcessingFee();

        return (int) Math.round(fare);
    }

    private boolean isPeakHour(String departureTime) {
        if (departureTime == null) return false;
        try {
            String t = departureTime.trim().toUpperCase();
            boolean pm = t.endsWith("PM");
            t = t.replace("AM", "").replace("PM", "").trim();
            String[] parts = t.split(":");
            int hour = Integer.parseInt(parts[0].trim());
            int minute = parts.length > 1 ? Integer.parseInt(parts[1].trim()) : 0;
            if (pm && hour != 12) hour += 12;
            if (!pm && hour == 12) hour = 0;
            int hhmm = hour * 100 + minute;
            return (hhmm >= 700 && hhmm <= 930) || (hhmm >= 1700 && hhmm <= 2000);
        } catch (Exception e) {
            return false;
        }
    }
}