package com.example.cnExpense.service;

import com.example.cnExpense.dal.ExpenseDal;
import com.example.cnExpense.entity.Expense;
import com.example.cnExpense.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.transaction.Transactional;

@Service
public class ExpenseService {

    @Autowired
    private ExpenseDal expenseDal;

    @Autowired
    private UserService userService;

    @Transactional
    public Expense saveExpense(Long userId, Expense expense) {
       User user = userService.getUserById(userId);
       double totalExpense = 0;
       if(user.isIsbudgetSet()){
           totalExpense = userService.getTotalExpense(userId) + expense.getAmount();
           if(totalExpense>user.getBudget()){
               throw new RuntimeException("Expense exceeds the set budget.");
           }
       }
       return expenseDal.saveExpense(userId,expense);
    }

    @Transactional
    public Expense getExpenseById(Long expenseId) {
        Expense expense = expenseDal.getExpenseById(expenseId);
        if(ObjectUtils.isEmpty(expense)){
            throw new RuntimeException("Expense with given id "+expenseId+" is not found");
        }
        return expense;
    }
}