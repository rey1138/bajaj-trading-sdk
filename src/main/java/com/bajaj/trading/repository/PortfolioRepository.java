package com.bajaj.trading.repository;

import com.bajaj.trading.model.Portfolio;
import org.springframework.stereotype.Repository;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class PortfolioRepository {
    private final ConcurrentHashMap<String, Portfolio> holdings = new ConcurrentHashMap<>();
    
    public void save(Portfolio portfolio) {
        holdings.put(portfolio.getSymbol(), portfolio);
    }
    
    public Optional<Portfolio> findBySymbol(String symbol) {
        return Optional.ofNullable(holdings.get(symbol));
    }
    
    public List<Portfolio> findAll() {
        return new ArrayList<>(holdings.values());
    }
    
    public void update(String symbol, Integer quantity, Double averagePrice) {
        Portfolio portfolio = holdings.get(symbol);
        if (portfolio != null) {
            portfolio.setQuantity(quantity);
            portfolio.setAveragePrice(averagePrice);
        }
    }
    
    public void remove(String symbol) {
        holdings.remove(symbol);
    }
}
