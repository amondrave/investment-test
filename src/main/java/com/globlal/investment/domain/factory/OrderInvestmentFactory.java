package com.globlal.investment.domain.factory;

import com.globlal.investment.domain.model.OrderInvesment;
import com.globlal.investment.domain.model.RangeValueOrder;

import java.math.BigDecimal;
import java.util.List;

public final class OrderInvestmentFactory {

    private OrderInvestmentFactory() {}

    public static OrderInvesment fondoColectivo() {
        return new OrderInvesment(
                "Inversión en Fondo Colectivo",
                List.of(
                        // Regla específica para Colombia
                        range("CO", bd("1000"), null),

                        range("OTHERS", bd("5000"), null)
                ),
                true
        );
    }

    public static OrderInvesment fondoPrivado() {
        return new OrderInvesment(
                "Fondo de Inversión Privado",
                List.of(
                        range("ALL", bd("10000"), null)
                ),
                false
        );
    }

    public static List<OrderInvesment> allProducts() {
        return List.of(fondoColectivo(), fondoPrivado());
    }

    private static RangeValueOrder range(String countryCode, BigDecimal min, BigDecimal max) {
        return new RangeValueOrder(min, max, countryCode);
    }

    private static BigDecimal bd(String value) {
        return new BigDecimal(value);
    }
}
