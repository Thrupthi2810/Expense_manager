package com.example.cnExpense.service;

import com.example.cnExpense.dal.UserDal;
import com.example.cnExpense.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import javax.transaction.Transactional;

@Service
public class UserService {
    
    @Autowired
    private UserDal userDal;

    @Transactional
    public User getUserById(Long id) {
        User user = userDal.getUserById(id);
        if(ObjectUtils.isEmpty(user)){
            throw new RuntimeException("User with given id "+id+" is not found");
        }
        return user;
    }

    @Transactional
    public User saveUser(User user) {
        return userDal.saveUser(user);
    }

    @Transactional
    public User editUser(Long userId, User user) {
        User oldUser = userDal.getUserById(userId);
        if(ObjectUtils.isEmpty(oldUser)){
            throw new RuntimeException("user is not found");
        }

        oldUser.setUsername(user.getUsername());
        oldUser.setNickname(user.getNickname());
        oldUser.setAddress(user.getAddress());
        oldUser.setEmail(user.getEmail());
        oldUser.setBudget(user.getBudget());
        oldUser.setIsbudgetSet(user.isIsbudgetSet());
        return userDal.updateUser(userId, oldUser);
    }

    @Transactional
    public User setBudget(Long userId, double budget) {
        User user = userDal.getUserById(userId);
        if(ObjectUtils.isEmpty(user)){
            throw new RuntimeException("User with given id "+userId+" is not found");
        }
        return userDal.setBudget(userId, budget);
    }

    @Transactional
    public double getTotalExpense(Long userId) {
        User user = userDal.getUserById(userId);
        if(ObjectUtils.isEmpty(user)){
            throw new RuntimeException("User with given id "+userId+" is not found");
        }
        return userDal.getTotalExpense(userId);
    }

    @Transactional
    public double getQuotation(Long userId) {
        User user = userDal.getUserById(userId);
        if(ObjectUtils.isEmpty(user)){
            throw new RuntimeException("User with given id "+userId+" is not found");
        }
        return userDal.getQuotation(userId);
    }

    @Transactional
    public double getAvgExpenseData(Long userId) {
        User user = userDal.getUserById(userId);
        if(ObjectUtils.isEmpty(user)){
            throw new RuntimeException("User with given id "+userId+" is not found");
        }
        return  userDal.getAvgExpenseData(userId);
    }
}