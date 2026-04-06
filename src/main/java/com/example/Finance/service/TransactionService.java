package com.example.Finance.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Finance.DTO.TransactionDTO;
import com.example.Finance.entity.Transaction;
import com.example.Finance.entity.Type;
import com.example.Finance.exception.ResourceNotFoundException;
import com.example.Finance.repository.TransactionRepository;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repo;

    public Transaction create(TransactionDTO dto) {

        Transaction t = new Transaction();
        t.setAmount(dto.getAmount());
        t.setCategory(dto.getCategory());
        t.setDate(LocalDate.now());
        t.setType(Type.valueOf(dto.getType().toUpperCase()));

        return repo.save(t);
    }

    public List<Transaction> getAll() {
        return repo.findAll();
    }

    public void delete(Long id) {
        Transaction t = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));
        repo.delete(t);
    }

    public Transaction update(Long id, Transaction t) {

        Transaction existing = repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Transaction not found"));

        existing.setAmount(t.getAmount());
        existing.setCategory(t.getCategory());
        existing.setType(t.getType());

        return repo.save(existing);
    }

    public List<Transaction> filter(String type, String category) {

        List<Transaction> list = repo.findAll();

        if (type != null) {
            list = list.stream()
                    .filter(t -> t.getType().name().equalsIgnoreCase(type))
                    .toList();
        }

        if (category != null) {
            list = list.stream()
                    .filter(t -> t.getCategory().equalsIgnoreCase(category))
                    .toList();
        }

        return list;
    }
}