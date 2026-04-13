-- ============================================================
-- data.sql  –  Sample seed data for Investment Tracker POC
-- Loaded by Spring Boot after Hibernate creates the schema.
-- ============================================================

-- Seed: one default portfolio
INSERT INTO portfolios (name, description, created_at, updated_at)
VALUES ('My Portfolio', 'Primary investment portfolio for POC', CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);

-- Seed: 5 sample investments in portfolio id=1
INSERT INTO investments (portfolio_id, symbol, name, quantity, purchase_price, purchase_date, investment_type, created_at, updated_at)
VALUES
    (1, 'RELIANCE',   'Reliance Industries Ltd',           10,  2450.75, '2024-01-15', 'STOCK',       CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, 'INFY',       'Infosys Ltd',                       25,  1780.50, '2024-02-20', 'STOCK',       CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, 'HDFCBANK',   'HDFC Bank Ltd',                     15,  1620.00, '2024-03-10', 'STOCK',       CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, 'NIFTYBEES',  'Nippon India ETF Nifty BeES',      100,   220.30, '2024-04-05', 'ETF',         CURRENT_TIMESTAMP, CURRENT_TIMESTAMP),
    (1, 'GOLDBEES',   'Nippon India ETF Gold BeES',        50,    65.80, '2024-05-12', 'ETF',         CURRENT_TIMESTAMP, CURRENT_TIMESTAMP);
