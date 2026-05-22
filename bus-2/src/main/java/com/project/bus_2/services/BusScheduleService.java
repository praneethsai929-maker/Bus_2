package com.project.bus_2.services;

import com.project.bus_2.entities.Bus;
import com.project.bus_2.entities.BusRoute;
import com.project.bus_2.entities.BusSchedule;
import com.project.bus_2.models.ReservationApiException;
import com.project.bus_2.repositories.BusRouteRepository;
import com.project.bus_2.repositories.BusRepository;
import com.project.bus_2.repositories.BusScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class BusScheduleService{
    @Autowired
    private BusRepository busRepository;
    @Autowired
    private BusScheduleRepository busScheduleRepository;

    @Autowired
    private BusRouteRepository busRouteRepository;

    public BusSchedule addSchedule(BusSchedule busSchedule) throws ReservationApiException {


        Bus bus = busRepository.save(busSchedule.getBus());
        BusRoute busRoute = busRouteRepository.save(busSchedule.getBusRoute());

        busSchedule.setBus(bus);
        busSchedule.setBusRoute(busRoute);


        final Boolean exists=busScheduleRepository.existsByBusAndBusRouteAndDepartureTime(
                busSchedule.getBus(),
                busSchedule.getBusRoute(),
                busSchedule.getDepartureTime());
        if (exists) {
            throw new ReservationApiException(HttpStatus.CONFLICT,"Duplicate Schedule");
        }


        return busScheduleRepository.save(busSchedule);
    }


    public List<BusSchedule> getAllBusSchedules() {
        return busScheduleRepository.findAll();
    }

    public List<BusSchedule> getScheduleByRoute(String routeName) {
        final BusRoute busRoute= busRouteRepository.findByRouteName(routeName).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"Not found") );

        return busScheduleRepository.findByBusRoute( busRoute).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"Not found") );
    }
}