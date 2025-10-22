package com.example.kitchen_service;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/kitchen")
public class KitchenController {

    private List<KitchenOrder> kitchenOrders = new ArrayList<>();
    private long nextId = 1;

    // 1️⃣ Получить все заказы на кухне
    @GetMapping
    public List<KitchenOrder> getAll() {
        return kitchenOrders;
    }

    // 2️⃣ Получить заказ на кухне по ID
    @GetMapping("/{id}")
    public KitchenOrder getById(@PathVariable long id) {
        for (KitchenOrder k : kitchenOrders) {
            if (k.getId() == id) {
                return k;
            }
        }
        throw new RuntimeException("Kitchen order not found");
    }

    // 3️⃣ Добавить заказ на приготовление
    @PostMapping
    public KitchenOrder create(@RequestBody KitchenOrder kitchenOrder) {
        kitchenOrder.setId(nextId++);
        kitchenOrders.add(kitchenOrder);
        return kitchenOrder;
    }

    // 4️⃣ Удалить заказ с кухни
    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        kitchenOrders.removeIf(k -> k.getId() == id);
    }
}
