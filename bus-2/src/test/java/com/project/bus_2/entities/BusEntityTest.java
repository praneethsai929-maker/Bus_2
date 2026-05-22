package com.project.bus_2.entities;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BusEntityTest {

    @Test
    @DisplayName("Bus: no-arg constructor creates instance with null fields")
    void bus_noArgConstructor() {
        Bus bus = new Bus();
        assertThat(bus.getBusId()).isNull();
        assertThat(bus.getBusName()).isNull();
        assertThat(bus.getBusNumber()).isNull();
        assertThat(bus.getBusType()).isNull();
        assertThat(bus.getTotalSeat()).isNull();
    }

    @Test
    @DisplayName("Bus: all-arg constructor stores all fields")
    void bus_allArgConstructor() {
        Bus bus = new Bus(10L, "Night Rider", "KA01AB9999", "Sleeper", 36);
        assertThat(bus.getBusId()).isEqualTo(10L);
        assertThat(bus.getBusName()).isEqualTo("Night Rider");
        assertThat(bus.getBusNumber()).isEqualTo("KA01AB9999");
        assertThat(bus.getBusType()).isEqualTo("Sleeper");
        assertThat(bus.getTotalSeat()).isEqualTo(36);
    }

    @Test
    @DisplayName("Bus: setters update fields correctly")
    void bus_setters() {
        Bus bus = new Bus();
        bus.setBusId(5L);
        bus.setBusName("City Shuttle");
        bus.setBusNumber("TN01ZZ0001");
        bus.setBusType("Mini");
        bus.setTotalSeat(20);

        assertThat(bus.getBusId()).isEqualTo(5L);
        assertThat(bus.getBusName()).isEqualTo("City Shuttle");
        assertThat(bus.getBusNumber()).isEqualTo("TN01ZZ0001");
        assertThat(bus.getBusType()).isEqualTo("Mini");
        assertThat(bus.getTotalSeat()).isEqualTo(20);
    }

    @Test
    @DisplayName("BusRoute: all-arg constructor stores all fields")
    void busRoute_allArgConstructor() {
        BusRoute route = new BusRoute(1L, "Route A", "Mumbai", "Pune", 150.0);
        assertThat(route.getRouteId()).isEqualTo(1L);
        assertThat(route.getRouteName()).isEqualTo("Route A");
        assertThat(route.getCityFrom()).isEqualTo("Mumbai");
        assertThat(route.getCityTo()).isEqualTo("Pune");
        assertThat(route.getDistanceInKm()).isEqualTo(150.0);
    }

    @Test
    @DisplayName("BusRoute: no-arg constructor creates instance with null fields")
    void busRoute_noArgConstructor() {
        BusRoute route = new BusRoute();
        assertThat(route.getRouteId()).isNull();
        assertThat(route.getRouteName()).isNull();
        assertThat(route.getCityFrom()).isNull();
        assertThat(route.getCityTo()).isNull();
        assertThat(route.getDistanceInKm()).isNull();
    }

    @Test
    @DisplayName("BusSchedule: setters and getters work")
    void busSchedule_settersAndGetters() {
        Bus bus = new Bus(1L, "Express A", "MH01AA0001", "AC", 40);
        BusRoute route = new BusRoute(1L, "Route A", "Delhi", "Agra", 200.0);

        BusSchedule schedule = new BusSchedule();
        schedule.setScheduleId(1L);
        schedule.setBus(bus);
        schedule.setBusRoute(route);
        schedule.setDepartureTime("08:00");
        schedule.setTicketPrice(300);
        schedule.setDiscount(10);
        schedule.setProcessingFee(20);

        assertThat(schedule.getScheduleId()).isEqualTo(1L);
        assertThat(schedule.getBus()).isEqualTo(bus);
        assertThat(schedule.getBusRoute()).isEqualTo(route);
        assertThat(schedule.getDepartureTime()).isEqualTo("08:00");
        assertThat(schedule.getTicketPrice()).isEqualTo(300);
        assertThat(schedule.getDiscount()).isEqualTo(10);
        assertThat(schedule.getProcessingFee()).isEqualTo(20);
    }

    @Test
    @DisplayName("Customer: setters and getters work")
    void customer_settersAndGetters() {
        Customer customer = new Customer();
        customer.setCustomerId(1L);
        customer.setCustomerName("Alice");
        customer.setMobile("9876543210");
        customer.setEmail("alice@example.com");

        assertThat(customer.getCustomerId()).isEqualTo(1L);
        assertThat(customer.getCustomerName()).isEqualTo("Alice");
        assertThat(customer.getMobile()).isEqualTo("9876543210");
        assertThat(customer.getEmail()).isEqualTo("alice@example.com");
    }

    @Test
    @DisplayName("Reservation: setters and getters work")
    void reservation_settersAndGetters() {
        Reservation reservation = new Reservation();
        reservation.setReservationId(1L);
        reservation.setTimestamp(1716000000L);
        reservation.setDepartureDate("2026-06-01");
        reservation.setTotalSeatBooked(2);
        reservation.setSeatNumbers("A1,A2");
        reservation.setReservationStatus("CONFIRMED");
        reservation.setTotalPrice(620);

        assertThat(reservation.getReservationId()).isEqualTo(1L);
        assertThat(reservation.getTimestamp()).isEqualTo(1716000000L);
        assertThat(reservation.getDepartureDate()).isEqualTo("2026-06-01");
        assertThat(reservation.getTotalSeatBooked()).isEqualTo(2);
        assertThat(reservation.getSeatNumbers()).isEqualTo("A1,A2");
        assertThat(reservation.getReservationStatus()).isEqualTo("CONFIRMED");
        assertThat(reservation.getTotalPrice()).isEqualTo(620);
    }
}
