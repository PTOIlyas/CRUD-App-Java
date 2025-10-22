package com.example.order_service;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private List<Order> orders = new ArrayList<>();
    private long nextId = 1;

    // 1️⃣ Получить все заказы
    @GetMapping
    public List<Order> getAll() {
        return orders;
    }

    // 2️⃣ Получить заказ по ID
    @GetMapping("/{id}")
    public Order getById(@PathVariable long id) {
        for (Order o : orders) {
            if (o.getId() == id) {
                return o;
            }
        }
        throw new RuntimeException("Order not found");
    }

    // 3️⃣ Создать новый заказ
    @PostMapping
    public Order create(@RequestBody Order order) {
        order.setId(nextId++);
        orders.add(order);
        return order;
    }

    // 4️⃣ Удалить заказ
    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        orders.removeIf(o -> o.getId() == id);
    }
}
