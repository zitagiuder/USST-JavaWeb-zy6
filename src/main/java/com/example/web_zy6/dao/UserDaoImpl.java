package com.example.web_zy6.dao;

import com.example.web_zy6.entity.User;

public class UserDaoImpl extends DaoImpl implements UserDao {
    @Override
    public int addUser(User user) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        return update(sql, user.getUsername(), user.getPassword());
    }

    @Override
    public User selectByUsername(String username) {
        String sql = "SELECT * FROM users WHERE username = ?";
        return getBean(User.class, sql, username);
    }

    @Override
    public User selectByLogin(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        return getBean(User.class, sql, username, password);
    }
}

