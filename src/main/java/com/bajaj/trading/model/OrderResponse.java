package com.bajaj.trading.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class OrderResponse {
    private String orderId;
    private String orderType;      // BUY or SELL
    private String status;
    private Boolean highRisk;
    private String executionReason;
}
