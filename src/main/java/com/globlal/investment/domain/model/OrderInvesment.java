package com.globlal.investment.domain.model;

import java.util.List;

public class OrderInvesment {

    private String name;
    private List<RangeValueOrder> rangeValueOrders;
    private Boolean isOpen;

    public OrderInvesment() {
    }

    public OrderInvesment(String name, List<RangeValueOrder> rangeValueOrders, Boolean isOpen) {
        this.name = name;
        this.rangeValueOrders = rangeValueOrders;
        this.isOpen = isOpen;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<RangeValueOrder> getRangeValueOrders() {
        return rangeValueOrders;
    }

    public void setRangeValueOrders(List<RangeValueOrder> rangeValueOrders) {
        this.rangeValueOrders = rangeValueOrders;
    }

    public Boolean getOpen() {
        return isOpen;
    }

    public void setOpen(Boolean open) {
        isOpen = open;
    }
}
