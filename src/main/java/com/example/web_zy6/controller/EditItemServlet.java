package com.example.web_zy6.controller;

import com.example.web_zy6.entity.Item;
import com.example.web_zy6.entity.User;
import com.example.web_zy6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/items/edit")
@MultipartConfig
public class EditItemServlet extends HttpServlet {
    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        int itemId = Integer.parseInt(req.getParameter("id"));

        Item item = itemService.getItemById(itemId);
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");

        if (user == null || !user.getUserId().equals(item.getUserId())) {
            resp.sendRedirect(req.getContextPath() + "/items");
            return;
        }

        req.setAttribute("item", item);
        req.getRequestDispatcher("/edit.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        int itemId = Integer.parseInt(req.getParameter("itemId"));

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        Item oldItem = itemService.getItemById(itemId);
        if (user == null || !user.getUserId().equals(oldItem.getUserId())) {
            resp.sendRedirect(req.getContextPath() + "/items");
            return;
        }

        String name = req.getParameter("name");
        String description = req.getParameter("description");
        BigDecimal price = new BigDecimal(req.getParameter("price"));
        Part part = req.getPart("imgFile");
        String uploadPath = getServletContext().getRealPath("/upload");
        String newImageUrl = itemService.handleImageUpload(part, uploadPath);
        String finalImageUrl = (newImageUrl != null) ? newImageUrl : oldItem.getImageUrl();

        Item newItem = new Item();
        newItem.setItemId(itemId);
        newItem.setName(name);
        newItem.setDescription(description);
        newItem.setPrice(price);
        newItem.setImageUrl(finalImageUrl);
        if (!itemService.updateItem(newItem)) {
            req.setAttribute("error", "编辑商品失败：价格不能为负数");
            req.getRequestDispatcher("/edit.jsp").forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/items");
    }
}
