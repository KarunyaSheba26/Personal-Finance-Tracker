package com.finance.controller;

import com.finance.entity.Transaction;
import com.finance.service.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping
    public Transaction create(@RequestBody com.finance.dto.TransactionDTO dto) {

        Transaction t = new Transaction();
        t.setTitle(dto.getTitle());
        t.setAmount(dto.getAmount());
        t.setType(dto.getType());

        return service.create(t);
    }

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Transaction getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable Long id,
                              @RequestBody com.finance.dto.TransactionDTO dto) {

        Transaction t = new Transaction();
        t.setTitle(dto.getTitle());
        t.setAmount(dto.getAmount());
        t.setType(dto.getType());

        return service.update(id, t);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.delete(id);
    }
}