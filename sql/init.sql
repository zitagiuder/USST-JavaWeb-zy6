-- 1. 用户表
CREATE TABLE users (
    userId INT AUTO_INCREMENT PRIMARY KEY COMMENT '用户ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(50) NOT NULL COMMENT '密码（MD5 密文）' 
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 物品表
CREATE TABLE items (
    itemId INT AUTO_INCREMENT PRIMARY KEY COMMENT '物品ID',
    name VARCHAR(100) NOT NULL COMMENT '名称',
    description VARCHAR(255) NOT NULL COMMENT '描述',
    price DECIMAL(10, 2) NOT NULL COMMENT '价格',
    imageUrl VARCHAR(255) DEFAULT 'default.jpg' COMMENT '图片URL',
    status INT DEFAULT 1 COMMENT '状态（1-在售；0-已售出/下架）',
    publishTime DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
    userId INT NOT NULL COMMENT '发布者ID',
    FOREIGN KEY (userId) REFERENCES users(userId) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='物品表';

-- 插入测试用户
-- 1. 用户名: zhangsan, 密码: 123456
INSERT INTO users (username, password) VALUES ('zhangsan', 'e10adc3949ba59abbe56e057f20f883e');
-- 2. 用户名: lisi, 密码: 123456
INSERT INTO users (username, password) VALUES ('lisi', 'e10adc3949ba59abbe56e057f20f883e');

-- 插入测试商品
-- 1. 张三发布的物品
INSERT INTO items (name, description, price, userId) VALUES
('二手 iPhone 14', '换新手机了，低价出，成色很新', 3500.00, 1),
('考研英语词汇书', '买来基本没看过，可以说是全新的', 15.50, 1);
-- 2. 李四发布的物品
INSERT INTO items (name, description, price, userId) VALUES
('罗技鼠标', '打游戏专用的，滚轮有点不灵', 50.00, 2),
('折叠自行车', '搬家带不走，同城自提', 200.00, 2);