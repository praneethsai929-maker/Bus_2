package com.project.bus_2.services;

import com.project.bus_2.entities.BusSchedule;
import com.project.bus_2.entities.Customer;
import com.project.bus_2.entities.Reservation;
import com.project.bus_2.models.ReservationApiException;
import com.project.bus_2.repositories.BusScheduleRepository;
import com.project.bus_2.repositories.CustomerRepository;
import com.project.bus_2.repositories.ReservationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private BusScheduleRepository busScheduleRepository;

    @Autowired
    private FareCalculationService fareCalculationService;

    public Reservation addReservation(Reservation reservation) {
        final Customer customer;
        final boolean doesCustomerExist = customerRepository.existsByMobileOrEmail(
                reservation.getCustomer().getMobile(), reservation.getCustomer().getEmail());

        if (doesCustomerExist) {
            customer = customerRepository.findByMobileOrEmail(
                    reservation.getCustomer().getMobile(), reservation.getCustomer().getEmail()).orElseThrow();
        } else {
            customer = customerRepository.save(reservation.getCustomer());
        }
        reservation.setCustomer(customer);

        int seatCount = reservation.getSeatNumbers().split(",").length;
        reservation.setTotalPrice(fareCalculationService.calculate(reservation.getBusSchedule()) * seatCount);

        return reservationRepository.save(reservation);
    }

    public List<Reservation> getAllReservation(){
        return reservationRepository.findAll();
    }

    public List<Reservation> getReservationByScheduleAndDepartureDate(Long scheduleId, String departureDate) {
        final BusSchedule schedule=busScheduleRepository.findById(scheduleId).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"Schedule not found"));
        return reservationRepository.findByBusScheduleAndDepartureDate(schedule,departureDate).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"Reservation not found"));
    }

    public List<Reservation> getReservationsByMobile(String mobile) {
        final Customer customer=customerRepository.findByMobile(mobile).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"No record found"));
        return reservationRepository.findByCustomer(customer).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"Reservation not found"));
    }
}
