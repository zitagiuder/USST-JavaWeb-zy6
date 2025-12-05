package com.example.web_zy6.dao;

import com.example.web_zy6.entity.Item;
import java.util.List;

public interface ItemDao extends Dao {
    int addItem(Item item);
    List<Item> selectByKeyword(String keyword);
    List<Item> selectAll();
    Item selectById(Integer itemId);
    int deleteById(Integer itemId);
    int updateItem(Item item);
}
