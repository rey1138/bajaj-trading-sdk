package com.bajaj.trading.controller;

import com.bajaj.trading.model.ApiResponse;
import com.bajaj.trading.model.Order;
import com.bajaj.trading.model.OrderRequest;
import com.bajaj.trading.model.OrderResponse;
import com.bajaj.trading.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
@Tag(name = "📝 Orders", description = "Place and manage trading orders (BUY/SELL)")
public class OrderController {
    
    @Autowired
    private OrderService orderService;
    
    @Operation(
        summary = "Place a New Order", 
        description = """
            Place a new BUY or SELL order for any tradable instrument.
            
            **Order Types:**
            - `MARKET` - Execute immediately at last traded price
            - `LIMIT` - Execute only if price conditions are met
            
            **AI Features:**
            - Orders >₹50,000 are flagged as `highRisk`
            - Returns clear `executionReason` for transparency
            
            **Validation:**
            - Quantity must be > 0
            - Price is mandatory for LIMIT orders
            - Symbol must exist in instruments list
            
            **Example:** `{"symbol":"RELIANCE","orderType":"BUY","orderStyle":"MARKET","quantity":10}`
            """
    )
    @PostMapping("/orders")
    public ResponseEntity<ApiResponse<OrderResponse>> placeOrder(
            @Valid @RequestBody OrderRequest request) {
        OrderResponse response = orderService.placeOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new ApiResponse<>("success", response));
    }
    
    @Operation(
        summary = "Get Order Status", 
        description = """
            Fetch complete details and current status of an order by its ID.
            
            **Order Statuses:**
            - `NEW` - Order created
            - `PLACED` - Order placed (LIMIT orders)
            - `EXECUTED` - Order successfully executed
            - `CANCELLED` - Order cancelled
            
            **Returns:** Full order details including execution reason and risk flag
            """
    )
    @GetMapping("/orders/{orderId}")
    public ResponseEntity<ApiResponse<Order>> getOrderStatus(@PathVariable String orderId) {
        Order order = orderService.getOrderById(orderId);
        return ResponseEntity.ok(new ApiResponse<>("success", order));
    }
}
