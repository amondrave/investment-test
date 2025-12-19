package com.globlal.investment.domain.model;

import java.math.BigDecimal;

public class RangeValueOrder {
    private BigDecimal minAmount;
    private BigDecimal maxAmount;

    private String countryCode;

    public RangeValueOrder() {}
    public RangeValueOrder(BigDecimal minAmount, BigDecimal maxAmount, String countryCode) {
        this.minAmount = minAmount;
        this.maxAmount = maxAmount;
        this.countryCode = countryCode;
    }

    public String getCountryCode() {
        return countryCode;
    }

    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }

    public BigDecimal getMinAmount() {
        return minAmount;
    }

    public void setMinAmount(BigDecimal minAmount) {
        this.minAmount = minAmount;
    }

    public BigDecimal getMaxAmount() {
        return maxAmount;
    }

    public void setMaxAmount(BigDecimal maxAmount) {
        this.maxAmount = maxAmount;
    }
}
