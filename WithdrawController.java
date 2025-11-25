package com.atm.controller;

import com.atm.model.User;
import com.atm.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class WithdrawController {

    @Autowired
    private UserService userService;

    @PostMapping("/withdraw")
    public String withdraw(@RequestParam String amount, HttpSession session) {
        User user = (User) session.getAttribute("user");
        if (user == null) {
            return "redirect:/";
        }
        try {
            double amt = Double.parseDouble(amount);
            if (userService.withdraw(amt)) {
                return "redirect:/dashboard";
            } else {
                return "redirect:/withdraw?error=1";
            }
        } catch (NumberFormatException e) {
            return "redirect:/withdraw?error=1";
        }
    }
}
