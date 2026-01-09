package com.bajaj.trading.model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class OrderRequest {
    @NotBlank(message = "Symbol is required")
    private String symbol;
    
    @NotBlank(message = "Order type is required (BUY or SELL)")
    private String orderType;  // BUY | SELL
    
    @NotBlank(message = "Order style is required (MARKET or LIMIT)")
    private String orderStyle; // MARKET | LIMIT
    
    @Min(value = 1, message = "Quantity must be greater than 0")
    private Integer quantity;
    
    private Double price;  // Mandatory for LIMIT orders
}
