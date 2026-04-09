package com.example.interview.service;

import com.example.interview.model.CustomerType;
import com.example.interview.model.FeeResponse;
import com.example.interview.model.OrderRequest;
import com.example.interview.model.Side;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderFeeServiceTest {

    private final OrderFeeService service = new OrderFeeService();

    @Test
    void calculateFee_retailBuy_smallAmount() {
        // amount = 50, RETAIL BUY, 1% = 0.5 -> MinFee = 1.0
        OrderRequest request = new OrderRequest(
                new BigDecimal("50"),
                Side.BUY,
                "ABC",
                CustomerType.RETAIL
        );

        FeeResponse response = service.calculateFee(request);

        assertEquals(new BigDecimal("1.00"), response.getFee());
        assertEquals(new BigDecimal("2.0000"), response.getEffectiveRate());
    }

    @Test
    void calculateFee_retailSell_largeAmount() {
        // amount = 1000, RETAIL SELL, 0.5% = 5.0
        OrderRequest request = new OrderRequest(
                new BigDecimal("1000"),
                Side.SELL,
                "XYZ",
                CustomerType.RETAIL
        );

        FeeResponse response = service.calculateFee(request);

        assertEquals(new BigDecimal("5.00"), response.getFee(),
                "Fee for RETAIL SELL 1000 should be 5.00 (0.5%)");

        assertEquals(new BigDecimal("0.5000"), response.getEffectiveRate());
    }
}