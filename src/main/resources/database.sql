DROP TABLE IF EXISTS stock_movement;
DROP TABLE IF EXISTS product;

CREATE TABLE product (
                         id           VARCHAR(36) PRIMARY KEY,
                         name         VARCHAR(150) NOT NULL,
                         description  VARCHAR(500),
                         unit_price   NUMERIC(12,2) NOT NULL
);


CREATE TABLE stock_movement (
                                id             VARCHAR(36) PRIMARY KEY,
                                created_at     TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                movement_type  VARCHAR(3) NOT NULL CHECK (movement_type IN ('IN', 'OUT')),
                                quantity       INT NOT NULL CHECK (quantity > 0),
                                product_id     VARCHAR(36) NOT NULL,

                                CONSTRAINT fk_stock_movement_product
                                    FOREIGN KEY (product_id)
                                        REFERENCES product(id)
                                        ON DELETE CASCADE
);

CREATE INDEX idx_stock_movement_product_id ON stock_movement(product_id);
CREATE INDEX idx_stock_movement_type ON stock_movement(movement_type);