

INSERT INTO product (id, name, description, unit_price) VALUES
                                                            ('p1', 'Clavier mécanique', 'Clavier mécanique RGB', 45.99),
                                                            ('p2', 'Souris sans fil', 'Souris ergonomique sans fil', 19.99),
                                                            ('p3', 'Écran 24 pouces', 'Écran Full HD 24"', 129.90);


INSERT INTO stock_movement (id, created_at, movement_type, quantity, product_id) VALUES
                                                                                     ('m1', '2026-08-01 09:00:00', 'IN',  50, 'p1'),
                                                                                     ('m2', '2026-08-05 14:30:00', 'OUT', 10, 'p1'),
                                                                                     ('m3', '2026-08-10 11:15:00', 'OUT', 5,  'p1');


INSERT INTO stock_movement (id, created_at, movement_type, quantity, product_id) VALUES
                                                                                     ('m4', '2026-08-02 10:00:00', 'IN',  100, 'p2'),
                                                                                     ('m5', '2026-08-08 16:45:00', 'OUT', 30,  'p2');


INSERT INTO stock_movement (id, created_at, movement_type, quantity, product_id) VALUES
    ('m6', '2026-08-03 08:20:00', 'IN',  20, 'p3');
Rédiger
