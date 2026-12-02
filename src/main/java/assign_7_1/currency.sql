
DROP DATABASE IF EXISTS currency_converter;
CREATE DATABASE currency_converter;
USE currency_converter;

CREATE TABLE Currency (
    abbreviation VARCHAR(10) NOT NULL,
    name VARCHAR(50) NOT NULL,
    rate DECIMAL(12, 4) NOT NULL,
    PRIMARY KEY (abbreviation)
);


INSERT INTO Currency (abbreviation, name, rate) VALUES
('USD', 'US Dollar', 1.0000),
('EUR', 'Euro', 0.9102),
('GBP', 'British Pound', 0.7625),
('NPR', 'Nepalese Rupee', 147.9800),
('INR', 'Indian Rupee', 92.6219),
('JPY', 'Japanese Yen', 158.8361),
('AUD', 'Australian Dollar', 1.5069),
('CAD', 'Canadian Dollar', 1.4329);


DROP USER IF EXISTS 'appuser'@'localhost';

CREATE USER 'appuser'@'localhost'
IDENTIFIED BY 'user';

GRANT SELECT ON currency_converter.*
TO 'appuser'@'localhost';