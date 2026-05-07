package com.project.bus_2.entities;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter


public class Bus {

    private Long busId;
    private String busName;
    private String busNumber;
    private String busType;
    private Integer totalSeat;

}
