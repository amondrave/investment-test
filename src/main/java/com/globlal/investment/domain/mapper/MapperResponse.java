package com.globlal.investment.domain.mapper;

import com.globlal.investment.domain.model.response.ResponseOrderModel;

import static com.globlal.investment.domain.StatusReasonResponse.APPROVED;
import static com.globlal.investment.domain.StatusReasonResponse.REJECTED_BELLOW_AMOUNT;
import static com.globlal.investment.domain.StatusReasonResponse.REJECTED_CLOSED;

public class MapperResponse {

    private MapperResponse() {}

    public static ResponseOrderModel isClosedOrderInvestment() {
        return new ResponseOrderModel(REJECTED_CLOSED.getStatus(), REJECTED_CLOSED.getReason());
    }


    public static ResponseOrderModel isBellowAmountOrderInvestment() {
        return new ResponseOrderModel(REJECTED_BELLOW_AMOUNT.getStatus(),
                REJECTED_BELLOW_AMOUNT.getReason());
    }

    public static ResponseOrderModel isApproved() {
        return new ResponseOrderModel(APPROVED.getStatus(),
                APPROVED.getReason());
    }
}
