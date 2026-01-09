package com.bajaj.trading.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Portfolio {
    private String symbol;
    private Integer quantity;
    private Double averagePrice;
    private Double currentValue;    // quantity * lastTradedPrice
}
