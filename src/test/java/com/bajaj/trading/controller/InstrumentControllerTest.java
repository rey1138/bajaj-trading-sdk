package com.bajaj.trading.controller;

import com.bajaj.trading.model.Instrument;
import com.bajaj.trading.repository.InstrumentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(InstrumentController.class)
class InstrumentControllerTest {
    
    @Autowired
    private MockMvc mockMvc;
    
    @MockBean
    private InstrumentRepository instrumentRepository;
    
    @Test
    void testGetInstruments() throws Exception {
        // Arrange
        List<Instrument> mockInstruments = Arrays.asList(
                new Instrument("RELIANCE", "NSE", "EQUITY", 2450.50),
                new Instrument("TCS", "NSE", "EQUITY", 3650.75)
        );
        when(instrumentRepository.findAll()).thenReturn(mockInstruments);
        
        // Act & Assert
        mockMvc.perform(get("/api/v1/instruments"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("success"))
                .andExpect(jsonPath("$.data").isArray())
                .andExpect(jsonPath("$.data[0].symbol").value("RELIANCE"))
                .andExpect(jsonPath("$.data[1].symbol").value("TCS"));
    }
}
