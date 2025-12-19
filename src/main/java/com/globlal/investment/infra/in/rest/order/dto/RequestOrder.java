package com.globlal.investment.infra.in.rest.order.dto;

import java.math.BigDecimal;

public record RequestOrder(
        BigDecimal amount,
        String countryType,
        String invesmentOrder

) {

}
