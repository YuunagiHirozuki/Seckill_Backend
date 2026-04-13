CREATE TABLE IF NOT EXISTS items
(
    id             BIGINT PRIMARY KEY AUTO_INCREMENT,
    title          VARCHAR(255) NOT NULL,
    shop           VARCHAR(255) NOT NULL,
    time           DATETIME,
    intro          TEXT,
    price          BIGINT,
    image          VARCHAR(255),
    stock          INT,
    quantity_limit INT,

    UNIQUE KEY uk_shop_title (shop, title),
    INDEX idx_shop (shop)
);

CREATE TABLE IF NOT EXISTS shops
(
    id    BIGINT PRIMARY KEY AUTO_INCREMENT,
    shop  VARCHAR(255) NOT NULL,
    image VARCHAR(255),

    UNIQUE KEY uk_shop (shop)
);

CREATE TABLE IF NOT EXISTS orders
(
    id          VARCHAR(255) PRIMARY KEY,
    user_id     BIGINT,
    item_id     BIGINT,
    quantity    INT,
    total_price BIGINT,
    status      VARCHAR(50),
    create_time DATETIME,
    order_no    VARCHAR(64) NOT NULL UNIQUE,

    UNIQUE KEY uk_order_no (order_no)
--     UNIQUE KEY uk_order (user_id, item_id)
);