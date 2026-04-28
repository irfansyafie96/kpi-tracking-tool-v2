CREATE TABLE kras (
    id SERIAL PRIMARY KEY,
    kra_name VARCHAR(100) NOT NULL,
    display_order INTEGER DEFAULT 0
);