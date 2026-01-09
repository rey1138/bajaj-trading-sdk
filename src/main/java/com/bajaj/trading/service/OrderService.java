package com.bajaj.trading.service;

import com.bajaj.trading.exception.ResourceNotFoundException;
import com.bajaj.trading.exception.ValidationException;
import com.bajaj.trading.model.*;
import com.bajaj.trading.repository.*;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Slf4j
@Service
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private InstrumentRepository instrumentRepository;
    
    @Autowired
    private OrderExecutionService executionService;
    
    public OrderResponse placeOrder(OrderRequest request) {
        log.info("Placing order: {} {} {} shares at {}",
                request.getOrderType(), request.getSymbol(), request.getQuantity(),
                request.getOrderStyle().equals("MARKET") ? "market price" : request.getPrice());
        
        // Validate symbol exists
        Instrument instrument = instrumentRepository.findBySymbol(request.getSymbol())
                .orElseThrow(() -> new ValidationException("Symbol '" + request.getSymbol() + "' not found"));
        
        // Validate LIMIT order has price
        if ("LIMIT".equalsIgnoreCase(request.getOrderStyle()) && request.getPrice() == null) {
            throw new ValidationException("Price is mandatory for LIMIT orders");
        }
        
        // Validate order type
        if (!request.getOrderType().equalsIgnoreCase("BUY") && 
            !request.getOrderType().equalsIgnoreCase("SELL")) {
            throw new ValidationException("Order type must be BUY or SELL");
        }
        
        // Validate order style
        if (!request.getOrderStyle().equalsIgnoreCase("MARKET") && 
            !request.getOrderStyle().equalsIgnoreCase("LIMIT")) {
            throw new ValidationException("Order style must be MARKET or LIMIT");
        }
        
        // Create order
        Order order = new Order();
        order.setOrderId(UUID.randomUUID().toString());
        order.setSymbol(request.getSymbol());
        order.setOrderType(request.getOrderType().toUpperCase());
        order.setOrderStyle(request.getOrderStyle().toUpperCase());
        order.setQuantity(request.getQuantity());
        order.setPrice(request.getPrice());
        order.setStatus("NEW");
        order.setTimestamp(LocalDateTime.now());
        
        // AI-Inspired Feature 1: Pre-order risk flag
        double orderValue = request.getQuantity() * 
                (request.getPrice() != null ? request.getPrice() : instrument.getLastTradedPrice());
        order.setHighRisk(orderValue > 50000);
        
        // Save order
        orderRepository.save(order);
        
        // Trigger execution simulation asynchronously
        executionService.simulateExecution(order, instrument);
        
        // AI-Inspired Feature 2: Explainable execution reason
        String executionReason;
        if ("MARKET".equals(order.getOrderStyle())) {
            executionReason = "Market order will execute immediately at last traded price";
        } else {
            executionReason = "Limit order placed; waiting for price match";
        }
        order.setExecutionReason(executionReason);
        orderRepository.update(order);
        
        log.info("Order placed successfully: {} (HighRisk: {})", order.getOrderId(), order.getHighRisk());
        
        return new OrderResponse(order.getOrderId(), order.getOrderType(), 
                order.getStatus(), order.getHighRisk(), executionReason);
    }
    
    public Order getOrderById(String orderId) {
        return orderRepository.findById(orderId)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + orderId));
    }
}
