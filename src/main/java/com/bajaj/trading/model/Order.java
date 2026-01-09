package com.bajaj.trading.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Order {
    private String orderId;         // UUID
    private String symbol;
    private String orderType;       // "BUY" | "SELL"
    private String orderStyle;      // "MARKET" | "LIMIT"
    private Integer quantity;       // must be > 0
    private Double price;           // mandatory for LIMIT orders
    private String status;          // "NEW" | "PLACED" | "EXECUTED" | "CANCELLED"
    private Boolean highRisk;       // true if orderValue > ₹50,000 (AI-inspired)
    private String executionReason; // Explainable execution (AI-inspired)
    private LocalDateTime timestamp;
}
