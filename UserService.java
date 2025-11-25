package com.atm.service;

import com.atm.model.User;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private User user = new User();

    public User getUser() {
        return user;
    }

    public boolean login(String username, String password) {
        return user.login(username, password);
    }

    public double getBalance() {
        return user.getBalance();
    }

    public void deposit(double amount) {
        user.deposit(amount);
    }

    public boolean withdraw(double amount) {
        return user.withdraw(amount);
    }
}
