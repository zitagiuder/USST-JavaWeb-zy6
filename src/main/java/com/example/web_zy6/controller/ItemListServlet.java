package com.example.web_zy6.controller;

import com.example.web_zy6.entity.Item;
import com.example.web_zy6.service.ItemService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet("/items")
public class ItemListServlet extends HttpServlet {
    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String keyword = req.getParameter("keyword");

        List<Item> items = itemService.searchItems(keyword);
        req.setAttribute("items", items);
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }
}
