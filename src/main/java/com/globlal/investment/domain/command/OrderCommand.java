package com.globlal.investment.domain.command;

import java.math.BigDecimal;

public class OrderCommand {
    private final BigDecimal amount;
    private final String countryType;
    private final String nameInvestment;

    public OrderCommand(BigDecimal amount, String countryType, String nameInvestment) {
        this.amount = amount;
        this.countryType = countryType;
        this.nameInvestment = nameInvestment;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getCountryType() {
        return countryType;
    }

    public String getNameInvestment() {
        return nameInvestment;
    }
}
