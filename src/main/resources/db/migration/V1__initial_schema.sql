CREATE SEQUENCE usr_seq START 1;

CREATE OR REPLACE FUNCTION generate_id(prefix TEXT, seq_name TEXT) RETURNS VARCHAR AS $$
DECLARE
    seq_num BIGINT;
BEGIN
    EXECUTE format('SELECT nextval(''%I'')', seq_name) INTO seq_num;
    RETURN prefix || to_char(NOW(), 'YYYYMMDD') || lpad(seq_num::text, 3, '0');
END;
$$ LANGUAGE plpgsql;

CREATE OR REPLACE FUNCTION generate_usr_id() RETURNS VARCHAR AS $$
BEGIN
    RETURN generate_id('USR', 'usr_seq');
END;
$$ LANGUAGE plpgsql;

CREATE TABLE usr (
     usr_id VARCHAR(30) PRIMARY KEY DEFAULT generate_usr_id(),
     usr_name VARCHAR(255) NOT NULL,
     usr_email VARCHAR(255) NOT NULL UNIQUE,
     usr_password VARCHAR(255) NOT NULL,
     cre_dt TIMESTAMP DEFAULT NOW(),
     upd_dt TIMESTAMP DEFAULT NOW()
);
