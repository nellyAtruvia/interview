package com.example.interview.model;

import java.math.BigDecimal;

public class OrderRequest {

    private BigDecimal amount;
    private Side side;
    private String instrument;
    private CustomerType customerType;

    public OrderRequest() {
    }

    public OrderRequest(BigDecimal amount, Side side, String instrument, CustomerType customerType) {
        this.amount = amount;
        this.side = side;
        this.instrument = instrument;
        this.customerType = customerType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public Side getSide() {
        return side;
    }

    public void setSide(Side side) {
        this.side = side;
    }

    public String getInstrument() {
        return instrument;
    }

    public void setInstrument(String instrument) {
        this.instrument = instrument;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }
}