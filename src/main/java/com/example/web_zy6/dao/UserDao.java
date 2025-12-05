package com.example.web_zy6.dao;

import com.example.web_zy6.entity.User;

public interface UserDao extends Dao {
    int addUser(User user);
    User selectByUsername(String username);
    User selectByLogin(String username, String password);
}

