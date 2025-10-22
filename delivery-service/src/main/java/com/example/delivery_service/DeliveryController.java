package com.example.delivery_service;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/deliveries")
public class DeliveryController {

    private List<Delivery> deliveries = new ArrayList<>();
    private long nextId = 1;

    @GetMapping
    public List<Delivery> getAll() {
        return deliveries;
    }

    @GetMapping("/{id}")
    public Delivery getById(@PathVariable long id) {
        for (Delivery d : deliveries) {
            if (d.getId() == id) {
                return d;
            }
        }
        throw new RuntimeException("Delivery not found");
    }

    @PostMapping
    public Delivery create(@RequestBody Delivery delivery) {
        delivery.setId(nextId++);
        deliveries.add(delivery);
        return delivery;
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        deliveries.removeIf(d -> d.getId() == id);
    }
}
