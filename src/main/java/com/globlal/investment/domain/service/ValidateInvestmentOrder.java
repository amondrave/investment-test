package com.globlal.investment.domain.service;

import com.globlal.investment.domain.command.OrderCommand;
import com.globlal.investment.domain.model.response.ResponseOrderModel;

public interface ValidateInvestmentOrder {

    ResponseOrderModel validateOrderInvestment(OrderCommand command);
}
