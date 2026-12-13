package com.example.cnExpense.dal;

import com.example.cnExpense.entity.Income;
import com.example.cnExpense.entity.User;
import com.example.cnExpense.service.UserService;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;

@Repository
public class IncomeDalImpl implements IncomeDal {

    @Autowired
    EntityManager entityManager;

    @Autowired
    UserService userService;

    @Override
    public Income getIncomeById(Long incomeId) {
      Session session = entityManager.unwrap(Session.class);
//      return session.get(Income.class, incomeId);
        return session.createQuery("from Income i where id=:incomeId", Income.class).setParameter("incomeId", incomeId).getSingleResult();
    }

    @Override
    public Income saveIncome(User user, Income newIncome) {
        Session session = entityManager.unwrap(Session.class);
        newIncome.setUser(user);
        session.save(newIncome);
        user.getIncomes().add(newIncome);
        return session.get(Income.class, newIncome.getId());
    }

    @Override
    public Income updateIncome(Long incomeId, Income income) {
        Session session = entityManager.unwrap(Session.class);
        session.update(income);
        return session.get(Income.class, income.getId());
    }

}


