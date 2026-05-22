package com.project.bus_2.services;


import com.project.bus_2.entities.BusRoute;
import com.project.bus_2.models.ReservationApiException;
import com.project.bus_2.repositories.BusRouteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusRouteService  {

    @Autowired
    private BusRouteRepository busRouteRepository;

    public BusRoute addRoute(BusRoute busRoute) {
        return busRouteRepository.save(busRoute);
    }

    public List<BusRoute> getAllBusRoutes() {
        return busRouteRepository.findAll();
    }

    public BusRoute getRouteByRouteName(String routeName) {
        return busRouteRepository.findByRouteName(routeName).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"No such route found"));
    }

    public BusRoute getRouteByCityFromAndCityTo(String cityFrom, String cityTo) {
        return busRouteRepository.findByCityFromAndCityTo(cityFrom,cityTo).orElseThrow(() -> new ReservationApiException(HttpStatus.BAD_REQUEST,"No such route found"));
    }
}