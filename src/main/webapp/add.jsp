<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>添加二手物品</title>
    <link rel="stylesheet" type="text/css" href="${pageContext.request.contextPath}/style.css" />
</head>
<body>
    <div class="container">
        <h1>添加二手物品</h1>
        <form action="${pageContext.request.contextPath}/items/add" method="post" enctype="multipart/form-data">
            <label>名称:</label>
            <input type="text" name="name" required>
            <label>描述:</label>
            <textarea name="description" required></textarea>
            <label>价格:</label>
            <input type="number" name="price" step="0.01" required>
            <label>图片:</label>
            <input type="file" name="imgFile">
            <button type="submit">添加</button>
        </form>
        <p class="error">${error}</p>
        <p><a href="${pageContext.request.contextPath}/items">返回二手物品列表</a></p>
    </div>
</body>
</html>
