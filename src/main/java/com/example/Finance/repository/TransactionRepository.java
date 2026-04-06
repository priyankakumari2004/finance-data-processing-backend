package com.example.Finance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.Finance.entity.Transaction;
import com.example.Finance.entity.Type;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(Long userId);

    List<Transaction> findByType(Type type);
}
