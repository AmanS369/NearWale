--liquibase formatted sql

--changeset aman:1
CREATE TABLE business_detail (
    business_id UUID PRIMARY KEY DEFAULT gen_random_uuid(), -- or use UUID() in MySQL
    name VARCHAR(255) NOT NULL,
    slug VARCHAR(255) UNIQUE,
    description TEXT,
    phone VARCHAR(20),
    email VARCHAR(100),
    category VARCHAR(255) NOT NULL, -- enum in Java, varchar in DB
    website_url VARCHAR(255),
    image_url VARCHAR(255),
    verified BOOLEAN NOT NULL DEFAULT FALSE,
    status VARCHAR(20) NOT NULL DEFAULT 'active', -- enum in Java, varchar in DB
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

--changeset aman:2
CREATE TABLE business_location (
    business_id UUID PRIMARY KEY, -- same id as business_detail.business_id
    latitude DECIMAL(10,8) NOT NULL,
    longitude DECIMAL(11,8) NOT NULL,
    state VARCHAR(100) NOT NULL,
    city VARCHAR(100) NOT NULL,
    pincode VARCHAR(20) NOT NULL,
    CONSTRAINT fk_business FOREIGN KEY (business_id) REFERENCES business_detail(business_id) ON DELETE CASCADE
);
