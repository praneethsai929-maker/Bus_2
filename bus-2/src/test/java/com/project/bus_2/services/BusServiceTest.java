package com.project.bus_2.services;

import com.project.bus_2.entities.Bus;
import com.project.bus_2.repositories.BusRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BusServiceTest {

    @Mock
    private BusRepository busRepository;

    @InjectMocks
    private BusService busService;

    private Bus bus1;
    private Bus bus2;

    @BeforeEach
    void setUp() {
        bus1 = new Bus(1L, "Express A", "MH12AB1234", "AC", 40);
        bus2 = new Bus(2L, "Express B", "MH12CD5678", "Non-AC", 50);
    }

    // --- addBus ---

    @Test
    @DisplayName("addBus: saves and returns the bus")
    void addBus_savesAndReturnsBus() {
        when(busRepository.save(any(Bus.class))).thenReturn(bus1);

        Bus result = busService.addBus(bus1);

        assertThat(result).isNotNull();
        assertThat(result.getBusId()).isEqualTo(1L);
        assertThat(result.getBusName()).isEqualTo("Express A");
        assertThat(result.getBusNumber()).isEqualTo("MH12AB1234");
        assertThat(result.getBusType()).isEqualTo("AC");
        assertThat(result.getTotalSeat()).isEqualTo(40);

        verify(busRepository, times(1)).save(bus1);
    }

    @Test
    @DisplayName("addBus: delegates to repository exactly once")
    void addBus_callsRepositorySaveOnce() {
        when(busRepository.save(any(Bus.class))).thenReturn(bus1);

        busService.addBus(bus1);

        verify(busRepository, times(1)).save(any(Bus.class));
        verifyNoMoreInteractions(busRepository);
    }

    @Test
    @DisplayName("addBus: propagates exception from repository")
    void addBus_propagatesRepositoryException() {
        when(busRepository.save(any(Bus.class))).thenThrow(new RuntimeException("DB error"));

        org.junit.jupiter.api.Assertions.assertThrows(RuntimeException.class,
                () -> busService.addBus(bus1));
    }

    // --- getAllBus ---

    @Test
    @DisplayName("getAllBus: returns all buses from repository")
    void getAllBus_returnsAllBuses() {
        when(busRepository.findAll()).thenReturn(Arrays.asList(bus1, bus2));

        List<Bus> result = busService.getAllBus();

        assertThat(result).hasSize(2);
        assertThat(result).containsExactly(bus1, bus2);
        verify(busRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getAllBus: returns empty list when no buses exist")
    void getAllBus_returnsEmptyList() {
        when(busRepository.findAll()).thenReturn(Collections.emptyList());

        List<Bus> result = busService.getAllBus();

        assertThat(result).isEmpty();
        verify(busRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("getAllBus: delegates to repository exactly once")
    void getAllBus_callsRepositoryFindAllOnce() {
        when(busRepository.findAll()).thenReturn(Collections.emptyList());

        busService.getAllBus();

        verify(busRepository, times(1)).findAll();
        verifyNoMoreInteractions(busRepository);
    }
}
