package com.example.todo.service;

import com.example.todo.entity.User;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import sample.common.dao.mapper.LoginMapper;

@Service
@Transactional
public class LoginService {

    private final LoginMapper loginMapper;

    public LoginService(LoginMapper loginMapper) {
        this.loginMapper = loginMapper;
    }

    @Transactional(readOnly = true)
    public User login(String username, String password) {
        User user = loginMapper.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    @Transactional(readOnly = true)
    public boolean existsByUsername(String username) {
        return loginMapper.findByUsername(username) != null;
    }

    public void register(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        loginMapper.insert(user);
    }
}