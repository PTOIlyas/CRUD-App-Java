package com.example.order_service;

import java.util.List;

public class Order {
    private long id;
    private String customerName;
    private List<String> items;
    private String status; // например: "CREATED", "CONFIRMED", "DELIVERED"

    public Order() {}

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public List<String> getItems() { return items; }
    public void setItems(List<String> items) { this.items = items; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
