package com.bajaj.trading.service;

import com.bajaj.trading.model.*;
import com.bajaj.trading.repository.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;
import java.util.UUID;

@Slf4j
@Service
public class OrderExecutionService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private TradeRepository tradeRepository;
    
    @Autowired
    private PortfolioService portfolioService;
    
    private final Random random = new Random();
    
    @Async
    public void simulateExecution(Order order, Instrument instrument) {
        log.info("Starting execution simulation for order: {}", order.getOrderId());
        
        if ("MARKET".equals(order.getOrderStyle())) {
            executeMarketOrder(order, instrument);
        } else {
            executeLimitOrder(order, instrument);
        }
    }
    
    private void executeMarketOrder(Order order, Instrument instrument) {
        try {
            // Market orders execute immediately
            Thread.sleep(500); // Small delay to simulate processing
            
            order.setStatus("EXECUTED");
            order.setExecutionReason("Market order executed immediately at last traded price");
            order.setPrice(instrument.getLastTradedPrice()); // Set execution price
            orderRepository.update(order);
            
            // Create trade record
            Trade trade = new Trade();
            trade.setTradeId(UUID.randomUUID().toString());
            trade.setOrderId(order.getOrderId());
            trade.setSymbol(order.getSymbol());
            trade.setQuantity(order.getQuantity());
            trade.setExecutionPrice(instrument.getLastTradedPrice());
            trade.setTimestamp(LocalDateTime.now());
            tradeRepository.save(trade);
            
            // Update portfolio
            portfolioService.updatePortfolio(order, instrument.getLastTradedPrice());
            
            log.info("Market order executed: {} at price {}", order.getOrderId(), 
                    instrument.getLastTradedPrice());
            
        } catch (InterruptedException e) {
            log.error("Error executing market order: {}", e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
    
    private void executeLimitOrder(Order order, Instrument instrument) {
        try {
            // Set status to PLACED first
            order.setStatus("PLACED");
            order.setExecutionReason("Limit order placed; waiting for price match");
            orderRepository.update(order);
            
            // Simulate delay (2-5 seconds)
            int delay = 2000 + random.nextInt(3000);
            Thread.sleep(delay);
            
            // Check if limit price matches
            boolean shouldExecute = false;
            if ("BUY".equals(order.getOrderType())) {
                // BUY limit order executes if limit price >= last traded price
                shouldExecute = order.getPrice() >= instrument.getLastTradedPrice();
            } else if ("SELL".equals(order.getOrderType())) {
                // SELL limit order executes if limit price <= last traded price
                shouldExecute = order.getPrice() <= instrument.getLastTradedPrice();
            }
            
            if (shouldExecute) {
                order.setStatus("EXECUTED");
                order.setExecutionReason("Limit order executed at specified price");
                orderRepository.update(order);
                
                // Create trade record
                Trade trade = new Trade();
                trade.setTradeId(UUID.randomUUID().toString());
                trade.setOrderId(order.getOrderId());
                trade.setSymbol(order.getSymbol());
                trade.setQuantity(order.getQuantity());
                trade.setExecutionPrice(order.getPrice());
                trade.setTimestamp(LocalDateTime.now());
                tradeRepository.save(trade);
                
                // Update portfolio
                portfolioService.updatePortfolio(order, order.getPrice());
                
                log.info("Limit order executed: {} at price {}", order.getOrderId(), order.getPrice());
            } else {
                log.info("Limit order not executed (price not matched): {}", order.getOrderId());
            }
            
        } catch (InterruptedException e) {
            log.error("Error executing limit order: {}", e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
