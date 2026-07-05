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
public class BusRoute {
        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long routeId;

        private String routeName;

        private String cityFrom;

        private String cityTo;

        private Double distanceInKm;

        private Double baseFare;
}
