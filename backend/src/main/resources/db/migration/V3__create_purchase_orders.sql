CREATE TABLE purchase_orders(
    id UUID PRIMARY KEY,
    order_number VARCHAR(255) NOT NULL,
    description VARCHAR(255) NOT NULL,
    amount NUMERIC(15, 2) NOT NULL,
    status VARCHAR(255) NOT NULL,
    owner_user_id UUID NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL

    CONSTRAINT chk_purchase_order_amount CHECK(amount >= 0),

    CONSTRAINT fk_purchase_orders_user
        FOREIGN KEY (owner_user_id)
        REFERENCES users(id)
);

CREATE INDEX idx_purchase_orders_owner_user_id
    ON purchase_orders(owner_user_id);