--liquibase formatted sql

--changeset shaurya:1
ALTER TABLE accounts DROP COLUMN created_at;
ALTER TABLE accounts DROP COLUMN account_type;
ALTER TABLE accounts DROP COLUMN email;
ALTER TABLE accounts DROP COLUMN phone;
