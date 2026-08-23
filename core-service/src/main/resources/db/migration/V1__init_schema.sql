CREATE TABLE users (
    id BIGSERIAL PRIMARY KEY,
    first_name VARCHAR(255) NOT NULL,
    last_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    phone VARCHAR(20),
    country VARCHAR(2) NOT NULL
);

CREATE TABLE merchants (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL UNIQUE,
    category VARCHAR(255) NOT NULL,
    country VARCHAR(2) NOT NULL,
    status VARCHAR(255) NOT NULL
);

CREATE TABLE transactions (
    id BIGSERIAL PRIMARY KEY,
    amount NUMERIC(19,4) NOT NULL,
    currency VARCHAR(3) NOT NULL,
    merchant VARCHAR(255) NOT NULL,
    card_id VARCHAR(255) NOT NULL,
    country VARCHAR(2) NOT NULL,
    timestamp TIMESTAMP WITH TIME ZONE NOT NULL,
    status VARCHAR(32) NOT NULL,
    risk_score NUMERIC(5,4) NOT NULL,
    CHECK (amount >= 0),
    CHECK (currency ~ '^[A-Z]{3}$'),
    CHECK (country ~ '^[A-Z]{2}$'),
    CHECK (risk_score >= 0 AND risk_score <= 1)
);

CREATE TABLE flagged_transactions (
    id BIGSERIAL PRIMARY KEY,
    transaction_id BIGINT NOT NULL,
    user_id BIGINT NOT NULL,
    merchant_id BIGINT NOT NULL,
    reason TEXT NOT NULL,
    risk_score NUMERIC(5,4) NOT NULL,
    status VARCHAR(255) NOT NULL,
    flagged_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_flagged_transaction_transaction
        FOREIGN KEY (transaction_id) REFERENCES transactions(id),
    CONSTRAINT fk_flagged_transaction_user
        FOREIGN KEY (user_id) REFERENCES users(id),
    CONSTRAINT fk_flagged_transaction_merchant
        FOREIGN KEY (merchant_id) REFERENCES merchants(id),
    CHECK (risk_score >= 0 AND risk_score <= 1)
);

CREATE INDEX idx_transactions_card_id ON transactions(card_id);
CREATE INDEX idx_transactions_status ON transactions(status);
CREATE INDEX idx_transactions_timestamp ON transactions(timestamp);
CREATE INDEX idx_transactions_country ON transactions(country);
CREATE INDEX idx_users_email ON users(email);
CREATE INDEX idx_merchants_name ON merchants(name);
CREATE INDEX idx_flagged_transactions_status ON flagged_transactions(status);
CREATE INDEX idx_flagged_transactions_flagged_at ON flagged_transactions(flagged_at);
