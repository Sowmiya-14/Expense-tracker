package com.sowmiya.expense_tracker;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseRepository expenseRepository;

    // Get all expenses
    public List<Expense> getAllExpenses() {
        return expenseRepository.findAll();
    }

    // Add new expense
    public Expense addExpense(Expense expense) {
        return expenseRepository.save(expense);
    }

    // Delete expense
    public void deleteExpense(Long id) {
        expenseRepository.deleteById(id);
    }

    // Update expense
    public Expense updateExpense(Long id, Expense expense) {
        expense.setId(id);
        return expenseRepository.save(expense);
    }

    // Get total income
    public Double getTotalIncome() {
        return expenseRepository.findByType("INCOME")
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Get total expense
    public Double getTotalExpense() {
        return expenseRepository.findByType("EXPENSE")
                .stream()
                .mapToDouble(Expense::getAmount)
                .sum();
    }

    // Get balance
    public Double getBalance() {
        return getTotalIncome() - getTotalExpense();
    }
}
