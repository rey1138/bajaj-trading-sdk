package com.bajaj.trading.repository;

import com.bajaj.trading.model.Trade;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

@Repository
public class TradeRepository {
    private final CopyOnWriteArrayList<Trade> trades = new CopyOnWriteArrayList<>();
    
    public Trade save(Trade trade) {
        trades.add(trade);
        return trade;
    }
    
    public List<Trade> findAll() {
        return new CopyOnWriteArrayList<>(trades);
    }
    
    public List<Trade> findByOrderId(String orderId) {
        return trades.stream()
                .filter(trade -> trade.getOrderId().equals(orderId))
                .toList();
    }
}
