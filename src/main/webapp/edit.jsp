<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>编辑二手物品</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css" />
</head>
<body>
    <div class="container">
        <h1>编辑二手物品</h1>
        <form action="${pageContext.request.contextPath}/items/edit" method="post" enctype="multipart/form-data">
            <input type="hidden" name="itemId" value="${item.itemId}">
            <label>名称:</label>
            <input type="text" name="name" value="${item.name}" required>
            <label>描述:</label>
            <textarea name="description" required>${item.description}</textarea>
            <label>价格:</label>
            <input type="number" name="price" step="0.01" value="${item.price}" required>
            <label>图片:</label>
            <input type="file" name="imgFile">
            <br>
            当前商品图片: <img src="${pageContext.request.contextPath}/${item.imageUrl}" alt="商品图片" width="100">
            <br>
            <button type="submit">更新</button>
        </form>
        <p class="error">${error}</p>
        <p><a href="${pageContext.request.contextPath}/items">返回二手商品列表</a></p>
    </div>
</body>
</html>
