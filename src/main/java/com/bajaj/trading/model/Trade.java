package com.bajaj.trading.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Trade {
    private String tradeId;         // UUID
    private String orderId;
    private String symbol;
    private Integer quantity;
    private Double executionPrice;
    private LocalDateTime timestamp;
}
