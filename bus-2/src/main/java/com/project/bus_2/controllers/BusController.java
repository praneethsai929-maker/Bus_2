package com.project.bus_2.controllers;

import com.project.bus_2.entities.Bus;
import com.project.bus_2.models.ResponseModel;
import com.project.bus_2.services.BusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bus")
public class BusController {
    @Autowired
    private BusService busService;
    @PostMapping("/add")
    public ResponseModel<Bus> addBus(@RequestBody Bus bus){
        final Bus savedBus= busService.addBus(bus);
        return new ResponseModel<>(HttpStatus.OK.value(), "bus successfully saved",savedBus);
    }

    @GetMapping("/all")
    public ResponseEntity<List<Bus>> getAllBus(){
        return ResponseEntity.ok(busService.getAllBus()) ;
    }

}