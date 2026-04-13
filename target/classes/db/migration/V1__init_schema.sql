-- V1__init_schema.sql
-- Initial schema for Investment Tracker POC
-- Managed by Flyway; DO NOT edit manually after first migration.

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id          BIGSERIAL PRIMARY KEY,
    username    VARCHAR(50)  NOT NULL UNIQUE,
    email       VARCHAR(100) NOT NULL UNIQUE,
    password    VARCHAR(255) NOT NULL,
    role        VARCHAR(20)  NOT NULL DEFAULT 'USER',
    created_at  TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);

-- Portfolios table
CREATE TABLE IF NOT EXISTS portfolios (
    id          BIGSERIAL PRIMARY KEY,
    user_id     BIGINT       NOT NULL REFERENCES users(id) ON DELETE CASCADE,
    name        VARCHAR(100) NOT NULL,
    description TEXT,
    created_at  TIMESTAMP    NOT NULL DEFAULT NOW(),
    updated_at  TIMESTAMP    NOT NULL DEFAULT NOW()
);

-- Investments table (placeholder – expand as needed)
CREATE TABLE IF NOT EXISTS investments (
    id              BIGSERIAL PRIMARY KEY,
    portfolio_id    BIGINT         NOT NULL REFERENCES portfolios(id) ON DELETE CASCADE,
    symbol          VARCHAR(20)    NOT NULL,
    name            VARCHAR(150)   NOT NULL,
    quantity        NUMERIC(18, 4) NOT NULL,
    purchase_price  NUMERIC(18, 4) NOT NULL,
    purchase_date   DATE           NOT NULL,
    investment_type VARCHAR(30)    NOT NULL,   -- e.g. STOCK, MUTUAL_FUND, ETF, CRYPTO
    created_at      TIMESTAMP      NOT NULL DEFAULT NOW(),
    updated_at      TIMESTAMP      NOT NULL DEFAULT NOW()
);
