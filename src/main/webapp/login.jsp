<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>登录</title>
    <link rel="stylesheet" type="text/css" href="style.css" />
</head>
<body>
    <div class="container">
        <h1>登录</h1>
        <form action="login" method="post">
            <label>用户名:</label>
            <input type="text" name="username" required>
            <label>密码:</label>
            <input type="password" name="password" required>
            <button type="submit">登录</button>
        </form>
        <p class="error">${error}</p>
        <p>还没有账号？<a href="register.jsp">在此注册</a></p>
        <p><a href="items">返回首页</a></p>
    </div>
</body>
</html>

