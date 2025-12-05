<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>二手商品市场</title>
    <link rel="stylesheet" type="text/css" href="style.css" />
</head>
<body>
    <div class="container">
        <div class="header">
            <h1>二手商品市场</h1>
            <div class="user-info">
                <c:if test="${not empty sessionScope.user}">
                    <span>${sessionScope.user.username}</span>
                    <a href="logout">Logout</a>
                </c:if>
                <c:if test="${empty sessionScope.user}">
                    <a href="login.jsp">Login</a>
                    <a href="register.jsp">Register</a>
                </c:if>
            </div>
        </div>

        <div class="search-bar">
            <form action="items" method="get">
                <input type="text" name="keyword" placeholder="搜索商品..." value="${param.keyword}">
                <button type="submit">搜索</button>
            </form>
        </div>

        <h2>二手商品列表</h2>
        <c:if test="${not empty sessionScope.user}">
            <a href="items/add" class="add-button">添加二手商品</a>
        </c:if>
        <table>
            <thead>
                <tr>
                    <th>图片</th>
                    <th>名称</th>
                    <th>描述</th>
                    <th>价格</th>
                    <th>发布者</th>
                    <c:if test="${not empty sessionScope.user}">
                        <th>操作</th>
                    </c:if>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="item" items="${items}">
                    <tr>
                        <td><img src="${pageContext.request.contextPath}/${item.imageUrl}" alt="商品图片" width="100"></td>
                        <td>${item.name}</td>
                        <td class="description-cell">${item.description}</td>
                        <td>${item.price}</td>
                        <td>${item.publisherName}</td>
                        <c:if test="${not empty sessionScope.user}">
                            <td>
                                <c:if test="${sessionScope.user.userId == item.userId}">
                                    <a href="items/edit?id=${item.itemId}">编辑</a>
                                    <a href="items/delete?id=${item.itemId}" onclick="return confirm('确认删除？')">删除</a>
                                </c:if>
                            </td>
                        </c:if>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </div>
</body>
</html>
