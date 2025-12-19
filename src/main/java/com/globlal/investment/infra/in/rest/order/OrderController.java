package com.globlal.investment.infra.in.rest.order;

import com.globlal.investment.domain.command.OrderCommand;
import com.globlal.investment.domain.model.response.ResponseOrderModel;
import com.globlal.investment.domain.service.ValidateInvestmentOrder;
import com.globlal.investment.infra.in.rest.order.dto.RequestOrder;
import com.globlal.investment.infra.in.rest.order.dto.ResponseOrder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class OrderController {
    private final ValidateInvestmentOrder validateInvestmentOrder;

    public OrderController(ValidateInvestmentOrder validateInvestmentOrder) {
        this.validateInvestmentOrder = validateInvestmentOrder;
    }

    @PostMapping("/validate-investment")
    public ResponseEntity<ResponseOrder> validateInvenstmentOrder(@RequestBody RequestOrder requestOrder) {
        var response = validateInvestmentOrder.validateOrderInvestment(buildCommand(requestOrder));
        return ResponseEntity.ok(buildResponse(response));
    }

    private ResponseOrder buildResponse(ResponseOrderModel responseOrderModel) {
        return new ResponseOrder(responseOrderModel.getStatus(), responseOrderModel.getReason());
    }

    private OrderCommand buildCommand(RequestOrder requestOrder) {
        return new OrderCommand(requestOrder.amount(),
                requestOrder.countryType(),
                requestOrder.invesmentOrder());
    }
}
