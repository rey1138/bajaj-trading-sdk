package com.bajaj.trading.service;

import com.bajaj.trading.exception.ResourceNotFoundException;
import com.bajaj.trading.exception.ValidationException;
import com.bajaj.trading.model.*;
import com.bajaj.trading.repository.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {
    
    @Mock
    private OrderRepository orderRepository;
    
    @Mock
    private InstrumentRepository instrumentRepository;
    
    @Mock
    private OrderExecutionService executionService;
    
    @InjectMocks
    private OrderService orderService;
    
    private Instrument mockInstrument;
    private OrderRequest validRequest;
    
    @BeforeEach
    void setUp() {
        mockInstrument = new Instrument("RELIANCE", "NSE", "EQUITY", 2450.50);
        
        validRequest = new OrderRequest();
        validRequest.setSymbol("RELIANCE");
        validRequest.setOrderType("BUY");
        validRequest.setOrderStyle("MARKET");
        validRequest.setQuantity(10);
    }
    
    @Test
    void testPlaceOrder_MarketOrder_Success() {
        // Arrange
        when(instrumentRepository.findBySymbol("RELIANCE")).thenReturn(Optional.of(mockInstrument));
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArguments()[0]);
        
        // Act
        OrderResponse response = orderService.placeOrder(validRequest);
        
        // Assert
        assertNotNull(response);
        assertNotNull(response.getOrderId());
        assertEquals("NEW", response.getStatus());
        assertFalse(response.getHighRisk()); // 10 * 2450.50 = 24,505 < 50,000
        assertNotNull(response.getExecutionReason());
        
        verify(orderRepository, times(2)).save(any(Order.class));
        verify(executionService, times(1)).simulateExecution(any(Order.class), any(Instrument.class));
    }
    
    @Test
    void testPlaceOrder_HighRiskFlag() {
        // Arrange
        validRequest.setQuantity(25); // 25 * 2450.50 = 61,262.5 > 50,000
        when(instrumentRepository.findBySymbol("RELIANCE")).thenReturn(Optional.of(mockInstrument));
        when(orderRepository.save(any(Order.class))).thenAnswer(i -> i.getArguments()[0]);
        
        // Act
        OrderResponse response = orderService.placeOrder(validRequest);
        
        // Assert
        assertTrue(response.getHighRisk());
    }
    
    @Test
    void testPlaceOrder_LimitOrderWithoutPrice_ThrowsValidationException() {
        // Arrange
        validRequest.setOrderStyle("LIMIT");
        validRequest.setPrice(null);
        when(instrumentRepository.findBySymbol("RELIANCE")).thenReturn(Optional.of(mockInstrument));
        
        // Act & Assert
        assertThrows(ValidationException.class, () -> orderService.placeOrder(validRequest));
    }
    
    @Test
    void testPlaceOrder_InvalidSymbol_ThrowsValidationException() {
        // Arrange
        validRequest.setSymbol("INVALID");
        when(instrumentRepository.findBySymbol("INVALID")).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(ValidationException.class, () -> orderService.placeOrder(validRequest));
    }
    
    @Test
    void testGetOrderById_NotFound_ThrowsResourceNotFoundException() {
        // Arrange
        when(orderRepository.findById("invalid-id")).thenReturn(Optional.empty());
        
        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> orderService.getOrderById("invalid-id"));
    }
}
