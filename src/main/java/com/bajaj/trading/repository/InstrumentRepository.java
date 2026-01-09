package com.bajaj.trading.repository;

import com.bajaj.trading.model.Instrument;
import org.springframework.stereotype.Repository;
import jakarta.annotation.PostConstruct;
import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InstrumentRepository {
    private final ConcurrentHashMap<String, Instrument> instruments = new ConcurrentHashMap<>();
    
    @PostConstruct
    public void init() {
        // Pre-populate with mock NSE/BSE instruments
        addInstrument(new Instrument("RELIANCE", "NSE", "EQUITY", 2450.50));
        addInstrument(new Instrument("TCS", "NSE", "EQUITY", 3650.75));
        addInstrument(new Instrument("INFY", "NSE", "EQUITY", 1520.30));
        addInstrument(new Instrument("HDFC", "NSE", "EQUITY", 1680.90));
        addInstrument(new Instrument("ICICIBANK", "NSE", "EQUITY", 950.25));
        addInstrument(new Instrument("SBIN", "NSE", "EQUITY", 580.40));
        addInstrument(new Instrument("BHARTIARTL", "NSE", "EQUITY", 1050.60));
        addInstrument(new Instrument("ITC", "NSE", "EQUITY", 420.35));
        addInstrument(new Instrument("HCLTECH", "NSE", "EQUITY", 1340.80));
        addInstrument(new Instrument("WIPRO", "NSE", "EQUITY", 450.55));
        addInstrument(new Instrument("AXISBANK", "NSE", "EQUITY", 1020.70));
        addInstrument(new Instrument("MARUTI", "NSE", "EQUITY", 9850.00));
        addInstrument(new Instrument("TATAMOTORS", "NSE", "EQUITY", 780.45));
        addInstrument(new Instrument("TATASTEEL", "NSE", "EQUITY", 140.20));
        addInstrument(new Instrument("SUNPHARMA", "NSE", "EQUITY", 1180.90));
        addInstrument(new Instrument("ONGC", "NSE", "EQUITY", 245.30));
        addInstrument(new Instrument("NTPC", "BSE", "EQUITY", 285.60));
        addInstrument(new Instrument("POWERGRID", "BSE", "EQUITY", 310.25));
        addInstrument(new Instrument("ULTRACEMCO", "BSE", "EQUITY", 8950.40));
        addInstrument(new Instrument("ASIANPAINT", "BSE", "EQUITY", 3250.75));
    }
    
    private void addInstrument(Instrument instrument) {
        instruments.put(instrument.getSymbol(), instrument);
    }
    
    public List<Instrument> findAll() {
        return new ArrayList<>(instruments.values());
    }
    
    public Optional<Instrument> findBySymbol(String symbol) {
        return Optional.ofNullable(instruments.get(symbol));
    }
    
    public boolean existsBySymbol(String symbol) {
        return instruments.containsKey(symbol);
    }
}
