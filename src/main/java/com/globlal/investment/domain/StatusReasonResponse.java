package com.globlal.investment.domain;

public enum StatusReasonResponse {
    REJECTED_CLOSED("REJECTED", "CLOSED ORDER"),
    REJECTED_BELLOW_AMOUNT("REJECTED", "IS BELLOW AMOUNT PERMIT"),
    APPROVED("APPROVED", "")
    ;

    StatusReasonResponse(String status, String reason) {
        this.status = status;
        this.reason = reason;
    }

    private final String status;
    private final  String reason;

    public String getStatus() {
        return status;
    }

    public String getReason() {
        return reason;
    }
}
