package com.example.web_zy6.dao;

import java.util.List;

public interface Dao {
    int update(String sql, Object... args);
    <T> T getBean(Class<T> clazz, String sql, Object... args);
    <T> List<T> getBeanList(Class<T> clazz, String sql, Object... args);
}
