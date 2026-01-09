package com.bajaj.trading.controller;

import com.bajaj.trading.model.ApiResponse;
import com.bajaj.trading.model.Instrument;
import com.bajaj.trading.repository.InstrumentRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "📊 Instruments", description = "Fetch tradable instruments with live prices")
public class InstrumentController {
    
    @Autowired
    private InstrumentRepository instrumentRepository;
    
    @Operation(
        summary = "Get All Tradable Instruments", 
        description = """
            Retrieves a list of all available tradable instruments (stocks) 
            with their current prices from NSE and BSE exchanges.
            
            **Returns:** List of 20+ pre-loaded stocks including RELIANCE, TCS, INFY, etc.
            
            **Use Case:** Fetch available symbols before placing orders
            """
    )
    @GetMapping("/instruments")
    public ResponseEntity<ApiResponse<List<Instrument>>> getInstruments() {
        List<Instrument> instruments = instrumentRepository.findAll();
        return ResponseEntity.ok(new ApiResponse<>("success", instruments));
    }
}
