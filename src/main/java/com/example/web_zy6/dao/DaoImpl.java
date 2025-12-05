package com.example.web_zy6.dao;

import com.example.web_zy6.utils.DBUtil;
import java.lang.reflect.Field;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DaoImpl implements Dao {
    @Override
    public int update(String sql, Object... args) {
        Connection conn = null;
        PreparedStatement pstmt = null;
        try {
            conn = DBUtil.getConnection();
            pstmt = conn.prepareStatement(sql);
            for (int i = 0; i < args.length; i++) {
                pstmt.setObject(i + 1, args[i]);
            }
            return pstmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            throw new RuntimeException("数据库更新失败", e);
        } finally {
            DBUtil.close(conn, pstmt, null);
        }
    }

    @Override
    public <T> T getBean(Class<T> clazz, String sql, Object... args) {
        List<T> list = getBeanList(clazz, sql, args);
        if (list != null && !list.isEmpty()) {
            return list.get(0);
        }
        return null;
    }

    @Override
    public <T> List<T> getBeanList(Class<T> clazz, String sql, Object... args) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        List<T> list = new ArrayList<>();
        try {
            conn = DBUtil.getConnection();
            ps = conn.prepareStatement(sql);
            if (args != null && args.length > 0) {
                for (int i = 0; i < args.length; i++) {
                    ps.setObject(i + 1, args[i]);
                }
            }
            rs = ps.executeQuery();
            ResultSetMetaData metaData = rs.getMetaData();
            int columnCount = metaData.getColumnCount();
            while (rs.next()) {
                T t = clazz.getDeclaredConstructor().newInstance();
                for (int i = 0; i < columnCount; i++) {
                    Object columnValue = rs.getObject(i + 1);
                    String columnLabel = metaData.getColumnLabel(i + 1);
                    try {
                        Field field = clazz.getDeclaredField(columnLabel);
                        field.setAccessible(true);
                        if (columnValue instanceof java.math.BigDecimal && field.getType() == Double.class) {
                            columnValue = ((java.math.BigDecimal) columnValue).doubleValue();
                        }
                        field.set(t, columnValue);
                    } catch (NoSuchFieldException e) {
                        continue;
                    }
                }
                list.add(t);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("数据库查询失败", e);
        } finally {
            DBUtil.close(conn, ps, rs);
        }
        return list;
    }
}
