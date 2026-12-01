CREATE TABLE products (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(200),
    cost NUMERIC(12, 2) NOT NULL CHECK(cost >= 0),
    price NUMERIC(12, 2) NOT NULL CHECK(price > 0)
)