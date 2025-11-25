package com.atm.controller;

import com.atm.model.User;
import com.atm.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DepositController {

    @Autowired
    private UserService userService;

    @PostMapping("/deposit")
    public String deposit(@RequestParam String amount, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }
        try {
            double amt = Double.parseDouble(amount);
            if (amt > 0) {
                userService.deposit(amt);
                return "redirect:/dashboard";
            } else {
                return "redirect:/deposit?error=1";
            }
        } catch (NumberFormatException e) {
            return "redirect:/deposit?error=1";
        }
    }
}
