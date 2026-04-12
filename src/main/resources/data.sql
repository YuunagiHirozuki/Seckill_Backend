INSERT INTO items(title, shop, time, intro, price, image, stock, quantity_limit)
VALUES ('Flora Colour',
        'Hirozuki',
        '2026-04-01 10:00:00',
        'Flora Colour\n以花与少女为主题的插画集',
        2500,
        '/images/1.png',
        300,
        5)ON DUPLICATE KEY
UPDATE title=
VALUES (title);

INSERT INTO shops(shop, image)
VALUES ('Hirozuki', '/images/avt.png')ON DUPLICATE KEY
UPDATE shop=
VALUES (shop);