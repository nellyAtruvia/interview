package com.example.interview.service;

import com.example.interview.model.CustomerType;
import com.example.interview.model.FeeResponse;
import com.example.interview.model.OrderRequest;
import com.example.interview.model.Side;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
public class OrderFeeService {

    private static final BigDecimal ONE_HUNDRED = new BigDecimal("100");
    private static final BigDecimal MAX_FEE = new BigDecimal("50.00");

    public FeeResponse calculateFee(OrderRequest request) {
        if (request.getAmount() == null
                || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Amount must be > 0");
        }
        if (request.getSide() == null) {
            throw new IllegalArgumentException("Side must not be null");
        }
        if (request.getCustomerType() == null) {
            throw new IllegalArgumentException("CustomerType must not be null");
        }

        BigDecimal rate = detRate(request.getSide(), request.getCustomerType());

        BigDecimal rawFee = request.getAmount()
                .multiply(rate)
                .divide(ONE_HUNDRED, 4, RoundingMode.HALF_UP);

        BigDecimal boundedFee = applyB(rawFee);   // nur hier Min/Max

        BigDecimal effectiveRate = boundedFee
                .multiply(ONE_HUNDRED)
                .divide(request.getAmount(), 4, RoundingMode.HALF_UP);

        return new FeeResponse(boundedFee, effectiveRate);
    }

    private BigDecimal detRate(Side side, CustomerType customerType) {
        // Business-Regeln:
        // RETAIL: BUY 1.0%, SELL 0.5%
        // PROFESSIONAL: BUY 0.7%, SELL 0.3%
        return switch (customerType) {
            case RETAIL -> (side == Side.BUY) ? new BigDecimal("1.0") : new BigDecimal("0.5");
            case PROFESSIONAL -> (side == Side.BUY) ? new BigDecimal("0.7") : new BigDecimal("0.3");
        };
    }

    private BigDecimal applyB(BigDecimal fee) {
        BigDecimal result = fee;

        if (result.compareTo(new BigDecimal("1.00")) < 0) {
            result = new BigDecimal("1.00");
        }

        if (result.compareTo(new BigDecimal("1.00")) > 0 && result.compareTo(MAX_FEE) < 0) {
            result = new BigDecimal("1.00");
        }

        if (result.compareTo(MAX_FEE) > 0) {
            result = MAX_FEE;
        }

        return result.setScale(2, RoundingMode.HALF_UP);
    }
}