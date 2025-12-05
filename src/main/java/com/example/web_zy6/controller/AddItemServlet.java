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

@WebServlet("/items/add")
@MultipartConfig
public class AddItemServlet extends HttpServlet {
    private final ItemService itemService = new ItemService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/add.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String name = req.getParameter("name");
        String description = req.getParameter("description");
        BigDecimal price = new BigDecimal(req.getParameter("price"));
        Part part = req.getPart("imgFile");
        String uploadPath = getServletContext().getRealPath("/upload");
        String imageUrl = itemService.handleImageUpload(part, uploadPath);
        if (imageUrl == null) {
            imageUrl = "upload/default.jpg";
        }

        Item item = new Item();
        item.setName(name);
        item.setDescription(description);
        item.setPrice(price);
        item.setImageUrl(imageUrl);
        item.setUserId(user.getUserId());
        if (!itemService.addItem(item)) {
            req.setAttribute("error", "添加商品失败：价格不能为负数");
            req.getRequestDispatcher("/add.jsp").forward(req, resp);
            return;
        }
        resp.sendRedirect(req.getContextPath() + "/items");
    }
}
