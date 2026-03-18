--liquibase formatted sql

--changeset shaurya:3
CREATE TABLE users (
    userID SERIAL PRIMARY KEY,
    username VARCHAR(50) NOT NULL,
    password VARCHAR(255) NOT NULL
);
