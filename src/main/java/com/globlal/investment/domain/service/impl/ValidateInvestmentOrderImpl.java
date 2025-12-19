package com.globlal.investment.domain.service.impl;

import com.globlal.investment.domain.command.OrderCommand;
import com.globlal.investment.domain.model.OrderInvesment;
import com.globlal.investment.domain.model.response.ResponseOrderModel;
import com.globlal.investment.domain.service.ValidateInvestmentOrder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

import static com.globlal.investment.domain.factory.OrderInvestmentFactory.allProducts;
import static com.globlal.investment.domain.mapper.MapperResponse.isApproved;
import static com.globlal.investment.domain.mapper.MapperResponse.isBellowAmountOrderInvestment;
import static com.globlal.investment.domain.mapper.MapperResponse.isClosedOrderInvestment;

@Service
public class ValidateInvestmentOrderImpl implements ValidateInvestmentOrder {
    @Override
    public ResponseOrderModel validateOrderInvestment(OrderCommand command) {
        List<OrderInvesment> orderInvesmentList = allProducts();
        var orderInvesment = orderInvesmentList.stream()
                .filter(o -> command.getNameInvestment().equalsIgnoreCase(o.getName()))
                .findFirst();
        return buildResponse(orderInvesment, command);
    }


    private ResponseOrderModel buildResponse(Optional<OrderInvesment> orderInvesment, OrderCommand command) {
        if(orderInvesment.isEmpty())
            throw new RuntimeException("Not Order investment found");
        var ordeInvestment = orderInvesment.get();
        return ordeInvestment.getOpen() ? validateOrderInvestmentAmount(ordeInvestment, command) : isClosedOrderInvestment();
    }

    private ResponseOrderModel validateOrderInvestmentAmount(OrderInvesment orderInvesment, OrderCommand command) {
        var rangeValuePermit = orderInvesment.getRangeValueOrders()
                .stream()
                .filter(r -> command.getCountryType().equalsIgnoreCase(r.getCountryCode()))
                .findFirst()
                .get();

        return command.getAmount()
                .compareTo(rangeValuePermit.getMinAmount() ) < 0 ?
                isBellowAmountOrderInvestment()
                : isApproved();
    }



}
