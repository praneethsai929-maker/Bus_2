package com.project.bus_2.controllers;

import tools.jackson.databind.json.JsonMapper;
import com.project.bus_2.entities.Bus;
import com.project.bus_2.services.BusService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BusController.class)
class BusControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private BusService busService;

    @Autowired
    private JsonMapper jsonMapper;

    private Bus bus1;
    private Bus bus2;

    @BeforeEach
    void setUp() {
        bus1 = new Bus(1L, "Express A", "MH12AB1234", "AC", 40);
        bus2 = new Bus(2L, "Express B", "MH12CD5678", "Non-AC", 50);
    }

    // --- POST /api/bus/add ---

    @Test
    @DisplayName("POST /api/bus/add: returns 200 with ResponseModel containing saved bus")
    void addBus_returns200WithResponseModel() throws Exception {
        when(busService.addBus(any(Bus.class))).thenReturn(bus1);

        mockMvc.perform(post("/api/bus/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonMapper.writeValueAsString(bus1)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.statusCode").value(200))
                .andExpect(jsonPath("$.message").value("bus successfully saved"))
                .andExpect(jsonPath("$.response.busId").value(1))
                .andExpect(jsonPath("$.response.busName").value("Express A"))
                .andExpect(jsonPath("$.response.busNumber").value("MH12AB1234"))
                .andExpect(jsonPath("$.response.busType").value("AC"))
                .andExpect(jsonPath("$.response.totalSeat").value(40));

        verify(busService, times(1)).addBus(any(Bus.class));
    }

    @Test
    @DisplayName("POST /api/bus/add: delegates to busService")
    void addBus_delegatesToService() throws Exception {
        when(busService.addBus(any(Bus.class))).thenReturn(bus2);

        mockMvc.perform(post("/api/bus/add")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(jsonMapper.writeValueAsString(bus2)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.response.busNumber").value("MH12CD5678"));

        verify(busService, times(1)).addBus(any(Bus.class));
        verifyNoMoreInteractions(busService);
    }

    @Test
    @DisplayName("POST /api/bus/add: returns 400 when body is missing")
    void addBus_returns400WhenBodyMissing() throws Exception {
        mockMvc.perform(post("/api/bus/add")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isBadRequest());
    }

    // --- GET /api/bus/all ---

    @Test
    @DisplayName("GET /api/bus/all: returns 200 with list of buses")
    void getAllBus_returns200WithBusList() throws Exception {
        when(busService.getAllBus()).thenReturn(Arrays.asList(bus1, bus2));

        mockMvc.perform(get("/api/bus/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].busId").value(1))
                .andExpect(jsonPath("$[0].busName").value("Express A"))
                .andExpect(jsonPath("$[0].busNumber").value("MH12AB1234"))
                .andExpect(jsonPath("$[1].busId").value(2))
                .andExpect(jsonPath("$[1].busName").value("Express B"))
                .andExpect(jsonPath("$[1].busNumber").value("MH12CD5678"));

        verify(busService, times(1)).getAllBus();
    }

    @Test
    @DisplayName("GET /api/bus/all: returns 200 with empty list when no buses exist")
    void getAllBus_returns200WithEmptyList() throws Exception {
        when(busService.getAllBus()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/bus/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(0)));

        verify(busService, times(1)).getAllBus();
    }

    @Test
    @DisplayName("GET /api/bus/all: returns 200 with single bus")
    void getAllBus_returns200WithSingleBus() throws Exception {
        when(busService.getAllBus()).thenReturn(Collections.singletonList(bus1));

        mockMvc.perform(get("/api/bus/all"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(1)))
                .andExpect(jsonPath("$[0].busType").value("AC"))
                .andExpect(jsonPath("$[0].totalSeat").value(40));
    }

    @Test
    @DisplayName("GET /api/bus/all: content type is JSON")
    void getAllBus_returnsJsonContentType() throws Exception {
        when(busService.getAllBus()).thenReturn(Collections.emptyList());

        mockMvc.perform(get("/api/bus/all"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON));
    }
}
