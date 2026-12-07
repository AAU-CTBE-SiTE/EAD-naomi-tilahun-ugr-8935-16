USE ai_order_db;

-- Seed customers. Existing test customer ID 1 is left unchanged.
INSERT INTO customers (id, first_name, last_name, email) VALUES
(101, 'Abebe', 'Kebede', 'abebe.kebede@example.com'),
(102, 'Sara', 'Bekele', 'sara.bekele@example.com'),
(103, 'Dawit', 'Mekonnen', 'dawit.mekonnen@example.com'),
(104, 'Hana', 'Tesfaye', 'hana.tesfaye@example.com'),
(105, 'Mimi', 'Getachew', 'mimi.getachew@example.com'),
(106, 'Daniel', 'Alemu', 'daniel.alemu@example.com'),
(107, 'Liya', 'Worku', 'liya.worku@example.com'),
(108, 'Yonas', 'Tadesse', 'yonas.tadesse@example.com'),
(109, 'Rahel', 'Solomon', 'rahel.solomon@example.com'),
(110, 'Nahom', 'Girma', 'nahom.girma@example.com'),
(111, 'Selam', 'Haile', 'selam.haile@example.com'),
(112, 'Mekdes', 'Assefa', 'mekdes.assefa@example.com'),
(113, 'Bereket', 'Desta', 'bereket.desta@example.com'),
(114, 'Eden', 'Ayele', 'eden.ayele@example.com'),
(115, 'Samuel', 'Abate', 'samuel.abate@example.com'),
(116, 'Martha', 'Kassa', 'martha.kassa@example.com'),
(117, 'Henok', 'Lemma', 'henok.lemma@example.com'),
(118, 'Tigist', 'Demissie', 'tigist.demissie@example.com'),
(119, 'Robel', 'Fikru', 'robel.fikru@example.com'),
(120, 'Betty', 'Negash', 'betty.negash@example.com')
ON DUPLICATE KEY UPDATE first_name=VALUES(first_name), last_name=VALUES(last_name), email=VALUES(email);

-- Seed orders. Existing test order ID 1 is left unchanged.
INSERT INTO orders (id, customer_id, product_name, quantity, price, ordered_at) VALUES
(2001, 101, 'Dell Laptop', 1, 65000.00, '2026-11-01 10:15:00'),
(2002, 101, 'Samsung Phone', 2, 18000.00, '2026-11-03 12:30:00'),
(2003, 102, 'Samsung 29', 1, 25000.00, '2026-11-04 09:20:00'),
(2004, 102, 'Wireless Mouse', 2, 1200.00, '2026-11-05 14:10:00'),
(2005, 102, 'HP Laptop', 1, 72000.00, '2026-11-08 11:00:00'),
(2006, 103, 'iPhone 15', 1, 95000.00, '2026-11-02 13:45:00'),
(2007, 103, 'Phone Case', 3, 800.00, '2026-11-09 15:00:00'),
(2008, 104, 'Samsung TV', 1, 58000.00, '2026-11-10 16:25:00'),
(2009, 104, 'HDMI Cable', 2, 900.00, '2026-11-11 10:10:00'),
(2010, 105, 'Lenovo Laptop', 1, 68000.00, '2026-11-12 08:30:00'),
(2011, 105, 'USB Drive', 4, 650.00, '2026-11-13 12:00:00'),
(2012, 106, 'Bluetooth Speaker', 2, 4500.00, '2026-11-14 09:40:00'),
(2013, 107, 'Samsung 29', 1, 25000.00, '2026-11-15 10:00:00'),
(2014, 107, 'Keyboard', 1, 2200.00, '2026-11-16 14:30:00'),
(2015, 108, 'iPad', 1, 85000.00, '2026-11-17 11:15:00'),
(2016, 108, 'Stylus Pen', 1, 3500.00, '2026-11-18 13:20:00'),
(2017, 109, 'Smart Watch', 2, 7500.00, '2026-11-19 16:00:00'),
(2018, 110, 'External SSD', 1, 12000.00, '2026-11-20 09:10:00'),
(2019, 110, 'USB-C Hub', 1, 2800.00, '2026-11-21 10:45:00'),
(2020, 111, 'Samsung Phone', 1, 18000.00, '2026-11-22 12:15:00'),
(2021, 112, 'HP Laptop', 1, 72000.00, '2026-11-23 08:50:00'),
(2022, 112, 'Wireless Mouse', 1, 1200.00, '2026-11-24 15:30:00'),
(2023, 113, 'Canon Printer', 1, 32000.00, '2026-11-25 11:40:00'),
(2024, 114, 'Monitor', 2, 14500.00, '2026-11-26 14:05:00'),
(2025, 115, 'Mechanical Keyboard', 1, 6500.00, '2026-11-27 09:25:00'),
(2026, 115, 'Mouse Pad', 2, 700.00, '2026-11-28 13:10:00'),
(2027, 116, 'Samsung 29', 1, 25000.00, '2026-11-29 10:30:00'),
(2028, 117, 'Gaming Headset', 1, 8500.00, '2026-11-30 16:45:00'),
(2029, 118, 'Power Bank', 2, 2800.00, '2026-12-01 09:15:00'),
(2030, 119, 'Smart Watch', 1, 7500.00, '2026-12-02 12:40:00'),
(2031, 120, 'Dell Laptop', 1, 65000.00, '2026-12-03 10:20:00'),
(2032, 101, 'Monitor', 1, 14500.00, '2026-12-04 14:00:00'),
(2033, 103, 'Wireless Earbuds', 2, 3200.00, '2026-12-04 15:30:00'),
(2034, 104, 'Power Bank', 1, 2800.00, '2026-12-05 09:00:00'),
(2035, 106, 'Samsung Phone', 1, 18000.00, '2026-12-05 11:25:00'),
(2036, 109, 'Tablet', 1, 42000.00, '2026-12-05 13:45:00'),
(2037, 112, 'USB Drive', 3, 650.00, '2026-12-06 10:10:00'),
(2038, 114, 'Bluetooth Speaker', 1, 4500.00, '2026-12-06 12:30:00'),
(2039, 117, 'Gaming Mouse', 1, 3900.00, '2026-12-06 15:15:00'),
(2040, 120, 'Keyboard', 1, 2200.00, '2026-12-07 09:30:00')
ON DUPLICATE KEY UPDATE customer_id=VALUES(customer_id), product_name=VALUES(product_name), quantity=VALUES(quantity), price=VALUES(price), ordered_at=VALUES(ordered_at);

-- Keep future auto-generated IDs above the imported IDs.
ALTER TABLE customers AUTO_INCREMENT = 121;
ALTER TABLE orders AUTO_INCREMENT = 2041;