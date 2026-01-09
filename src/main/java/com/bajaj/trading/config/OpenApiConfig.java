package com.bajaj.trading.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("🏦 Bajaj Trading SDK API")
                        .version("1.0.0")
                        .description("""
                                **Wrapper SDK for Trading APIs - Campus Hiring Assignment**
                                
                                This API provides simulation of core trading workflows for stock broking operations.
                                
                                ## 📌 Features
                                
                                - 🔍 **Fetch Tradable Instruments** - View 20+ NSE/BSE stocks
                                - 📊 **Order Management** - Place BUY/SELL orders with MARKET/LIMIT styles
                                - 💼 **Portfolio Tracking** - Real-time holdings with P&L
                                - 📈 **Trade History** - View all executed trades
                                - ⚡ **Async Execution** - Market orders execute in ~500ms
                                
                                ## 🌟 AI-Inspired Features
                                
                                - **🚨 Risk Flagging**: Orders >₹50,000 automatically marked as high-risk
                                - **💡 Explainable Execution**: Clear reasons for order status changes
                                
                                ## 🔧 Technical Stack
                                
                                - Java 17 + Spring Boot 3.2.1
                                - In-memory storage (thread-safe)
                                - RESTful JSON APIs
                                - Comprehensive validation & error handling
                                
                                ## 📝 Notes
                                
                                - This is a **simulation** - no real market connectivity
                                - Data resets on application restart
                                - All prices are mock/static values
                                """)
                        .contact(new Contact()
                                .name("Bajaj Broking")
                                .email("support@bajajbroking.com")));
    }
}
