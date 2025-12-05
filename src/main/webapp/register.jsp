<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册</title>
    <link rel="stylesheet" type="text/css" href="style.css" />
</head>
<body>
    <div class="container">
        <h1>注册</h1>
        <form action="register" method="post">
            <label>用户名:</label>
            <input type="text" name="username" required>
            <label>密码:</label>
            <input type="password" name="password" required>
            <button type="submit">注册</button>
        </form>
        <p class="error">${error}</p>
        <p>已有账号？请在此登录<a href="login.jsp">在此登录</a></p>
        <p><a href="items">返回首页</a></p>
    </div>
</body>
</html>

