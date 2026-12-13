package com.example.cnExpense.dal;

import com.example.cnExpense.entity.User;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.persistence.EntityManager;

@Repository
public class UserDalImpl implements UserDal {

    @Autowired
    EntityManager entityManager;

    @Override
    public User getUserById(Long id) {
      Session session = entityManager.unwrap(Session.class);
      return session.get(User.class, id);
    }

    @Override
    public User saveUser(User user) {
        Session session = entityManager.unwrap(Session.class);
        session.save(user);
        return session.get(User.class, user.getId());
    }

    @Override
    public User updateUser(Long userId, User user) {
        Session session = entityManager.unwrap(Session.class);
        session.update(user);
        return session.get(User.class, user.getId());
    }

    @Override
    public User setBudget(Long userId, double budget) {
        Session session = entityManager.unwrap(Session.class);
        User user = session.get(User.class, userId);
        user.setIsbudgetSet(true);
        user.setBudget(budget);
        return session.get(User.class, userId);
    }

    @Override
    public double getTotalExpense(Long userId) {
        Session session = entityManager.unwrap(Session.class);
        return session.createQuery("select coalesce(sum(e.amount), 0.0) from Expense e where e.user.id=:userId", Double.class).setParameter("userId",userId).getSingleResult();
    }

    @Override
    public double getQuotation(Long userId) {
        Session session = entityManager.unwrap(Session.class);
        double totalIncome = session.createQuery("select coalesce(sum(i.amount), 0.0) from Income i where i.user.id=:userId", Double.class).setParameter("userId",userId).getSingleResult();
        return  totalIncome - getTotalExpense(userId);
    }

    @Override
    public double getAvgExpenseData(Long userId) {
        Session session = entityManager.unwrap(Session.class);
        Long expenseCount = session.createQuery("select count(e) from Expense e where e.user.id=:userId", Long.class).setParameter("userId",userId).getSingleResult();
        double totalExpense = getTotalExpense(userId);
        if(expenseCount==0){
            return 0.0;
        }
        return totalExpense/expenseCount;
    }
}


