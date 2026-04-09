package com.example.interview.model;

import java.math.BigDecimal;

public class FeeResponse {

    private BigDecimal fee;
    private BigDecimal effectiveRate;

    public FeeResponse() {
    }

    public FeeResponse(BigDecimal fee, BigDecimal effectiveRate) {
        this.fee = fee;
        this.effectiveRate = effectiveRate;
    }

    public BigDecimal getFee() {
        return fee;
    }

    public void setFee(BigDecimal fee) {
        this.fee = fee;
    }

    public BigDecimal getEffectiveRate() {
        return effectiveRate;
    }

    public void setEffectiveRate(BigDecimal effectiveRate) {
        this.effectiveRate = effectiveRate;
    }
}