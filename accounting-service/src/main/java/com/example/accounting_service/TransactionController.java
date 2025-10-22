package com.example.accounting_service;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private List<Transaction> transactions = new ArrayList<>();
    private long nextId = 1;

    // Получить все транзакции
    @GetMapping
    public List<Transaction> getAll() {
        return transactions;
    }

    // Получить одну по ID
    @GetMapping("/{id}")
    public Transaction getById(@PathVariable long id) {
        for (Transaction t : transactions) {
            if (t.getId() == id) {
                return t;
            }
        }
        throw new RuntimeException("Transaction not found");
    }

    // Добавить новую транзакцию
    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        transaction.setId(nextId++);
        transactions.add(transaction);
        return transaction;
    }

    // Удалить транзакцию
    @DeleteMapping("/{id}")
    public void delete(@PathVariable long id) {
        transactions.removeIf(t -> t.getId() == id);
    }
}
