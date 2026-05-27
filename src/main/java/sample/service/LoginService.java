package sample.service;

import org.springframework.stereotype.Service;
import sample.common.dao.entity.User;
import sample.common.dao.mapper.LoginMapper;

@Service
public class LoginService {

    private final LoginMapper loginMapper;

    public LoginService(LoginMapper loginMapper) {
        this.loginMapper = loginMapper;
    }

    public User login(String username, String password) {
        User user = loginMapper.findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public boolean existsByUsername(String username) {
        User user = loginMapper.findByUsername(username);
        return user != null;
    }

    public void register(String username, String password) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        loginMapper.insert(user);
    }
}