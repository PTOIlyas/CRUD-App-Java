package com.example.delivery_service;

public class Delivery {
    private long id;
    private long orderId;
    private String address;
    private String courier;
    private String status; // например: "ON_THE_WAY", "DELIVERED"

    public Delivery() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getOrderId() { return orderId; }
    public void setOrderId(long orderId) { this.orderId = orderId; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getCourier() { return courier; }
    public void setCourier(String courier) { this.courier = courier; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
