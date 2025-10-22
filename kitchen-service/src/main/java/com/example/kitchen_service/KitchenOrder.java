package com.example.kitchen_service;

public class KitchenOrder {
    private long id;
    private long orderId;
    private String cookName;
    private String status; // например: "IN_PROGRESS", "DONE"

    public KitchenOrder() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getOrderId() { return orderId; }
    public void setOrderId(long orderId) { this.orderId = orderId; }

    public String getCookName() { return cookName; }
    public void setCookName(String cookName) { this.cookName = cookName; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
