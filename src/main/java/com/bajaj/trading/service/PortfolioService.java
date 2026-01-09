package com.bajaj.trading.service;

import com.bajaj.trading.model.Order;
import com.bajaj.trading.model.Portfolio;
import com.bajaj.trading.repository.InstrumentRepository;
import com.bajaj.trading.repository.PortfolioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
public class PortfolioService {
    
    @Autowired
    private PortfolioRepository portfolioRepository;
    
    @Autowired
    private InstrumentRepository instrumentRepository;
    
    public List<Portfolio> getCurrentPortfolio() {
        List<Portfolio> portfolios = portfolioRepository.findAll();
        
        // Update current values based on latest traded prices
        portfolios.forEach(portfolio -> {
            instrumentRepository.findBySymbol(portfolio.getSymbol()).ifPresent(instrument -> {
                portfolio.setCurrentValue(portfolio.getQuantity() * instrument.getLastTradedPrice());
            });
        });
        
        return portfolios;
    }
    
    public synchronized void updatePortfolio(Order order, Double executionPrice) {
        log.info("Updating portfolio for order: {} {} {} @ {}", 
                order.getOrderType(), order.getSymbol(), order.getQuantity(), executionPrice);
        
        Portfolio portfolio = portfolioRepository.findBySymbol(order.getSymbol())
                .orElse(new Portfolio(order.getSymbol(), 0, 0.0, 0.0));
        
        if ("BUY".equals(order.getOrderType())) {
            // Calculate new average price
            int totalQuantity = portfolio.getQuantity() + order.getQuantity();
            double totalCost = (portfolio.getQuantity() * portfolio.getAveragePrice()) + 
                             (order.getQuantity() * executionPrice);
            double newAveragePrice = totalCost / totalQuantity;
            
            portfolio.setQuantity(totalQuantity);
            portfolio.setAveragePrice(newAveragePrice);
            
        } else if ("SELL".equals(order.getOrderType())) {
            int newQuantity = portfolio.getQuantity() - order.getQuantity();
            
            if (newQuantity < 0) {
                log.warn("Insufficient quantity for SELL order: {}", order.getOrderId());
                return;
            }
            
            portfolio.setQuantity(newQuantity);
            
            // If all sold, remove from portfolio
            if (newQuantity == 0) {
                portfolioRepository.remove(order.getSymbol());
                log.info("Portfolio cleared for symbol: {}", order.getSymbol());
                return;
            }
        }
        
        // Update current value
        instrumentRepository.findBySymbol(order.getSymbol()).ifPresent(instrument -> {
            portfolio.setCurrentValue(portfolio.getQuantity() * instrument.getLastTradedPrice());
        });
        
        portfolioRepository.save(portfolio);
        log.info("Portfolio updated: {} - Qty: {}, Avg Price: {}", 
                portfolio.getSymbol(), portfolio.getQuantity(), portfolio.getAveragePrice());
    }
}
