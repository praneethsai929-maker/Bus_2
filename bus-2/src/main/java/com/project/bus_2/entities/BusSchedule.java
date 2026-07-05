package com.project.bus_2.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class BusSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long scheduleId;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "bus_id")
    private Bus bus;
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "bus_route_id")
    private BusRoute busRoute;

    private String departureTime;

    private Integer ticketPrice;

    private Integer discount;

    private Integer processingFee;

    private java.time.LocalDate scheduleDate;
}