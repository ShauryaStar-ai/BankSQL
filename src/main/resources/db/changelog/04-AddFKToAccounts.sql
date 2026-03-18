--liquibase formatted sql

--changeset shaurya:4
ALTER TABLE accounts ADD COLUMN userID INT;

ALTER TABLE accounts
ADD CONSTRAINT fk_accounts_users
FOREIGN KEY (userID)
REFERENCES users(userID);