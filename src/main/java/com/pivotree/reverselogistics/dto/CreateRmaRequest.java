package com.pivotree.reverselogistics.dto;

public class CreateRmaRequest {
    private String orderId;
    private String customerId;
    private String itemCategory;
    private String itemCondition;
    private int priorReturns;
    private int totalOrdersForCustomer;

    // Standard Java Getters and Setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getItemCategory() { return itemCategory; }
    public void setItemCategory(String itemCategory) { this.itemCategory = itemCategory; }

    public String getItemCondition() { return itemCondition; }
    public void setItemCondition(String itemCondition) { this.itemCondition = itemCondition; }

    public int getPriorReturns() { return priorReturns; }
    public void setPriorReturns(int priorReturns) { this.priorReturns = priorReturns; }

    public int getTotalOrdersForCustomer() { return totalOrdersForCustomer; }
    public void setTotalOrdersForCustomer(int totalOrdersForCustomer) { this.totalOrdersForCustomer = totalOrdersForCustomer; }
}