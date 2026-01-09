package com.bajaj.trading.controller;

import com.bajaj.trading.model.ApiResponse;
import com.bajaj.trading.model.Trade;
import com.bajaj.trading.repository.TradeRepository;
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
@Tag(name = "💹 Trades", description = "View executed trade history")
public class TradeController {
    
    @Autowired
    private TradeRepository tradeRepository;
    
    @Operation(
        summary = "Get All Executed Trades", 
        description = """
            Retrieves the complete history of all executed trades.
            
            **Trade Information:**
            - Trade ID and Order ID mapping
            - Execution price and quantity
            - Timestamp of execution
            
            **Note:** Only EXECUTED orders appear in trade history
            """
    )
    @GetMapping("/trades")
    public ResponseEntity<ApiResponse<List<Trade>>> getTrades() {
        List<Trade> trades = tradeRepository.findAll();
        return ResponseEntity.ok(new ApiResponse<>("success", trades));
    }
}
