package com.example.todo.controller;

import com.example.todo.service.LoginService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {

    private final LoginService loginService;

    public RegisterController(LoginService loginService) {
        this.loginService = loginService;
    }

    @GetMapping("/register")
    public String registerForm() {
        return "task/register";
    }

    @PostMapping("/register")
    public String register(@RequestParam String username,
                           @RequestParam String password,
                           Model model) {

        if (loginService.existsByUsername(username)) {
            model.addAttribute("error", "このユーザー名は既に使用されています");
            return "task/register";
        }

        loginService.register(username, password);
        model.addAttribute("success", "登録が完了しました。ログインしてください。");
        return "task/login";
    }
}