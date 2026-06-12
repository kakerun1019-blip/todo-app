package com.example.todo.controller;

import com.example.todo.entity.User;
import com.example.todo.service.LoginService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/login")
    public String loginForm() {
        return "task/login";
    }

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password,
                        HttpSession session, Model model) {

        User user = loginService.login(username, password);

        if (user != null) {
            session.setAttribute("loginUser", user);
            return "redirect:/tasks";
        } else {
            model.addAttribute("error", "ユーザー名またはパスワードが違います");
            return "task/login";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();   
        return "redirect:/login";
    }
}