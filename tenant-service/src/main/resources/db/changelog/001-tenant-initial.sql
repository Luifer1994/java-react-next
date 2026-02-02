--liquibase formatted sql

--changeset author:tenant-initial
CREATE TABLE locations (
    id UUID PRIMARY KEY,
    name VARCHAR(255) NOT NULL
);

CREATE TABLE location_products (
    id UUID PRIMARY KEY,
    location_id UUID NOT NULL,
    product_id UUID NOT NULL,
    CONSTRAINT fk_location FOREIGN KEY (location_id) REFERENCES locations(id)
);
