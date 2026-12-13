package com.example.cnExpense.service;

import com.example.cnExpense.dal.IncomeDal;
import com.example.cnExpense.entity.Income;
import com.example.cnExpense.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.transaction.Transactional;

@Service
public class IncomeService {
   
    @Autowired
    private IncomeDal incomeDal;

    @Transactional
    public Income getIncomeById(Long incomeId) {
        Income income = incomeDal.getIncomeById(incomeId);
        if(ObjectUtils.isEmpty(income)){
            throw new RuntimeException("income with given id "+incomeId+" is not found");
        }
        return income;
    }

    @Transactional
    public Income saveIncome(User user,Income income) {
        return incomeDal.saveIncome(user, income);
    }

    @Transactional
    public Income editIncome(Long incomeId, Income income) {
       Income oldIncome = incomeDal.getIncomeById(incomeId);
       if(ObjectUtils.isEmpty(oldIncome)){
           throw new RuntimeException("income is not found");
       }
       oldIncome.setDescription(income.getDescription());
       oldIncome.setAmount(income.getAmount());
       oldIncome.setDate(income.getDate());
       oldIncome.setIncomeType(income.getIncomeType());
       oldIncome.setUser(oldIncome.getUser());

       return incomeDal.updateIncome(incomeId, oldIncome);
    }
}