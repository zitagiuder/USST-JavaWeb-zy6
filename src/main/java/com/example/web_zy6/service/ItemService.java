package com.example.web_zy6.service;

import com.example.web_zy6.dao.ItemDao;
import com.example.web_zy6.dao.ItemDaoImpl;
import com.example.web_zy6.entity.Item;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

public class ItemService {
    private final ItemDao itemDao = new ItemDaoImpl();

    public String handleImageUpload(Part part, String uploadPath) throws IOException {
        if (part == null || part.getSize() == 0) {
            return null;
        }

        String submittedFileName = part.getSubmittedFileName();
        String ext = submittedFileName.substring(submittedFileName.lastIndexOf("."));
        String fileName = UUID.randomUUID().toString() + ext;

        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        part.write(uploadPath + File.separator + fileName);
        return "upload/" + fileName;
    }

    public Item getItemById(int itemId) {
        return itemDao.selectById(itemId);
    }

    public List<Item> searchItems(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return itemDao.selectAll();
        } else {
            return itemDao.selectByKeyword(keyword.trim());
        }
    }

    public boolean addItem(Item item) {
        if (item.getPrice().compareTo(java.math.BigDecimal.ZERO) < 0) {
            return false;
        }
        return itemDao.addItem(item) > 0;
    }

    public boolean deleteItem(Integer itemId) {
        return itemDao.deleteById(itemId) > 0;
    }

    public boolean updateItem(Item item) {
        if (item.getPrice().compareTo(java.math.BigDecimal.ZERO) < 0) {
            return false;
        }
        return itemDao.updateItem(item) > 0;
    }
}
