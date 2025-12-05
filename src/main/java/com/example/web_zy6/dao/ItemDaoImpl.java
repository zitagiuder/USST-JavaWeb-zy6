package com.example.web_zy6.dao;

import com.example.web_zy6.entity.Item;
import java.util.List;

public class ItemDaoImpl extends DaoImpl implements ItemDao {
    @Override
    public int addItem(Item item) {
        String sql = "INSERT INTO items (name, description, price, imageUrl, userId) VALUES (?, ?, ?, ?, ?)";
        return update(sql, item.getName(), item.getDescription(), item.getPrice(), item.getImageUrl(), item.getUserId());
    }

    @Override
    public List<Item> selectByKeyword(String keyword) {
        String sql = "SELECT * FROM items WHERE name LIKE ? OR description LIKE ? ORDER BY publishTime DESC";
        String keywordPattern = "%" + keyword.trim() + "%";
        return getBeanList(Item.class, sql, keywordPattern, keywordPattern);
    }

    @Override
    public List<Item> selectAll() {
        String sql = "SELECT i.*, u.username as publisherName " +
                "FROM items i " +
                "LEFT JOIN users u ON i.userId = u.userId " +
                "ORDER BY i.publishTime DESC";
        return getBeanList(Item.class, sql);
    }

    @Override
    public Item selectById(Integer itemId) {
        String sql = "SELECT * FROM items WHERE itemId = ?";
        return getBean(Item.class, sql, itemId);
    }

    @Override
    public int deleteById(Integer itemId) {
        String sql = "DELETE FROM items WHERE itemId = ?";
        return update(sql, itemId);
    }

    @Override
    public int updateItem(Item item) {
        String sql = "UPDATE items SET name=?, description=?, price=?, imageUrl=? WHERE itemId=?";
        return update(sql, item.getName(), item.getDescription(), item.getPrice(), item.getImageUrl(), item.getItemId());
    }
}

