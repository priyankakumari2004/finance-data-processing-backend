package com.example.Finance.service;

import java.util.*;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Finance.entity.Transaction;
import com.example.Finance.entity.Type;
import com.example.Finance.repository.TransactionRepository;

@Service
public class DashboardService {

    @Autowired
    private TransactionRepository repo;

    public Map<String, Object> getSummary() {

        List<Transaction> list = repo.findAll();

        double income = list.stream()
                .filter(t -> t.getType() == Type.INCOME)
                .mapToDouble(Transaction::getAmount)
                .sum();

        double expense = list.stream()
                .filter(t -> t.getType() == Type.EXPENSE)
                .mapToDouble(Transaction::getAmount)
                .sum();

        // Category wise
        Map<String, Double> categoryWise = list.stream()
                .collect(Collectors.groupingBy(
                        Transaction::getCategory,
                        Collectors.summingDouble(Transaction::getAmount)
                ));

        // Recent transactions (sorted)
        List<Transaction> recent = list.stream()
                .sorted(Comparator.comparing(Transaction::getDate,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(5)
                .toList();

        Map<String, Object> response = new HashMap<>();
        response.put("totalIncome", income);
        response.put("totalExpense", expense);
        response.put("netBalance", income - expense);
        response.put("totalTransactions", list.size());
        response.put("categoryWise", categoryWise);
        response.put("recentTransactions", recent);

        return response;
    }
}