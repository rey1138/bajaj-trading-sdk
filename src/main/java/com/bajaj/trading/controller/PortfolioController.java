package com.bajaj.trading.controller;

import com.bajaj.trading.model.ApiResponse;
import com.bajaj.trading.model.Portfolio;
import com.bajaj.trading.service.PortfolioService;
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
@Tag(name = "💼 Portfolio", description = "View holdings and calculate P&L")
public class PortfolioController {
    
    @Autowired
    private PortfolioService portfolioService;
    
    @Operation(
        summary = "Get Current Portfolio", 
        description = """
            Fetch current portfolio holdings with live valuations.
            
            **Portfolio Details:**
            - Stock symbol and quantity held
            - Average purchase price
            - Current market value (quantity × last traded price)
            
            **Calculation:**
            - Updates dynamically based on executed BUY/SELL orders
            - Average price recalculated on each BUY
            - Holdings removed when fully sold
            """
    )
    @GetMapping("/portfolio")
    public ResponseEntity<ApiResponse<List<Portfolio>>> getPortfolio() {
        List<Portfolio> portfolio = portfolioService.getCurrentPortfolio();
        return ResponseEntity.ok(new ApiResponse<>("success", portfolio));
    }
}
