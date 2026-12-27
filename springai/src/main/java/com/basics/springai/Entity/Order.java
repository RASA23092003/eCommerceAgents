package com.basics.springai.Entity;

import java.time.LocalDate;

public class Order {

    private String orderId;
    private String customerName;
    private String productName;
    private int quantity;
    private double totalAmount;
    private String orderStatus;
    private LocalDate deliveredOn;
    private LocalDate orderedOn;

    // Constructor
    public Order(String orderId, String customerName, String productName, int quantity,
             double totalAmount, String orderStatus, LocalDate deliveredOn, LocalDate orderedOn) {
    this.orderId = orderId;
    this.customerName = customerName;
    this.productName = productName;
    this.quantity = quantity;
    this.totalAmount = totalAmount;
    this.orderStatus = orderStatus;
    this.deliveredOn = deliveredOn;
    this.orderedOn = orderedOn;
}

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }

    public LocalDate getDeliveredOn() {
        return deliveredOn;
    }

    public void setDeliveredOn(LocalDate deliveredOn) {
        this.deliveredOn = deliveredOn;
    }

    public LocalDate getOrderedOn() {
        return orderedOn;
    }

    public void setOrderedOn(LocalDate orderedOn) {
        this.orderedOn = orderedOn;
    }
}