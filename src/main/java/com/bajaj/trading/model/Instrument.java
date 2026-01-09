package com.bajaj.trading.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Instrument {
    private String symbol;          // e.g., "RELIANCE"
    private String exchange;        // "NSE" | "BSE"
    private String instrumentType;  // "EQUITY"
    private Double lastTradedPrice; // e.g., 2450.50
}
