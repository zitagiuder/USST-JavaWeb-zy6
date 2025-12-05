package com.example.web_zy6.controller;

import com.example.web_zy6.entity.Item;
import com.example.web_zy6.entity.User;
import com.example.web_zy6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/items/delete")
public class DeleteItemServlet extends HttpServlet {
    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        int itemId = Integer.parseInt(req.getParameter("id"));

        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        Item item = itemService.getItemById(itemId);

        if (user == null || item == null || !user.getUserId().equals(item.getUserId())) {
            resp.sendRedirect(req.getContextPath() + "/items");
            return;
        }

        itemService.deleteItem(itemId);
        resp.sendRedirect(req.getContextPath() + "/items");
    }
}
