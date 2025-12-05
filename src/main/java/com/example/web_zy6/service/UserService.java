package com.example.web_zy6.service;

import com.example.web_zy6.dao.UserDao;
import com.example.web_zy6.dao.UserDaoImpl;
import com.example.web_zy6.entity.User;
import com.example.web_zy6.utils.MD5Util;

public class UserService {
    private final UserDao userDao = new UserDaoImpl();

    public boolean register(User user) {
        if (userDao.selectByUsername(user.getUsername()) != null) {
            return false;
        }
        String encryptedPwd = MD5Util.encrypt(user.getPassword());
        user.setPassword(encryptedPwd);
        return userDao.addUser(user) > 0;
    }

    public User login(String username, String password) {
        String encryptedPwd = MD5Util.encrypt(password);
        return userDao.selectByLogin(username, encryptedPwd);
    }
}
