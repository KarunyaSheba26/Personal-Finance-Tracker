package com.finance.service;

import com.finance.entity.Transaction;
import com.finance.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    public Transaction create(Transaction t) {
        return repository.save(t);
    }

    public List<Transaction> getAll() {
        return repository.findAll();
    }

    public Transaction getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));
    }
    public Transaction update(Long id, Transaction t) {
        Transaction existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        existing.setTitle(t.getTitle());
        existing.setAmount(t.getAmount());
        existing.setType(t.getType());

        return repository.save(existing);
    }

    public String delete(Long id) {
        Transaction t = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transaction not found"));

        repository.delete(t);
        return "Deleted successfully";
    }
}