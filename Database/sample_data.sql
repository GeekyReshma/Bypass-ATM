-- Sample Data for Bypass ATM Access System
-- Insert sample users and data for testing

USE atm_bypass_db;

-- Insert sample users
INSERT INTO users (account_number, name, balance, email, phone, address) VALUES
('ACC001', 'John Doe', 5000.00, 'john.doe@email.com', '123-456-7890', '123 Main Street, City, State 12345'),
('ACC002', 'Jane Smith', 7500.50, 'jane.smith@email.com', '234-567-8901', '456 Oak Avenue, City, State 12345'),
('ACC003', 'Robert Johnson', 3200.75, 'robert.johnson@email.com', '345-678-9012', '789 Pine Road, City, State 12345'),
('ACC004', 'Emily Davis', 8900.25, 'emily.davis@email.com', '456-789-0123', '321 Elm Street, City, State 12345'),
('ACC005', 'Michael Brown', 1500.00, 'michael.brown@email.com', '567-890-1234', '654 Maple Drive, City, State 12345');

-- Insert sample permission (approved, expires in 1 hour)
INSERT INTO permissions (account_number, status, request_date, expiry_date, requested_amount, requester_details) VALUES
('ACC001', 'APPROVED', NOW(), DATE_ADD(NOW(), INTERVAL 1 HOUR), 500.00, 'Emergency withdrawal request - Family member'),
('ACC002', 'APPROVED', NOW(), DATE_ADD(NOW(), INTERVAL 2 HOUR), 1000.00, 'Authorized withdrawal - Trusted agent');

-- Insert sample transactions
INSERT INTO transactions (account_number, transaction_type, amount, transaction_date, status, description) VALUES
('ACC001', 'WITHDRAWAL', 200.00, DATE_SUB(NOW(), INTERVAL 2 DAY), 'SUCCESS', 'Regular withdrawal'),
('ACC001', 'DEPOSIT', 500.00, DATE_SUB(NOW(), INTERVAL 1 DAY), 'SUCCESS', 'Account deposit'),
('ACC002', 'WITHDRAWAL', 300.50, DATE_SUB(NOW(), INTERVAL 3 DAY), 'SUCCESS', 'Cash withdrawal'),
('ACC003', 'WITHDRAWAL', 100.00, DATE_SUB(NOW(), INTERVAL 1 DAY), 'SUCCESS', 'ATM withdrawal');

