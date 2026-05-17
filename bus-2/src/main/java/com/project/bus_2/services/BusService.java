package com.project.bus_2.services;

import com.project.bus_2.entities.Bus;
import com.project.bus_2.repositories.BusRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BusService {
    @Autowired
    private BusRepository busRepository;
    public Bus addBus(Bus bus) {
        return busRepository.save(bus);
    }

    public List<Bus> getAllBus() {
        return busRepository.findAll();
    }
}