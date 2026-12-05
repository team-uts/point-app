INSERT
IGNORE INTO `point_templates` (template_name, ext_template_id, owner_type, is_active, issuance_starts_at, issuance_ends_at, issuance_amount_type, issuance_amount, issuance_percentage, max_issuance_amount, issuance_currency, expiration_type, expiration_period, expires_at, created_at, created_by, updated_at, updated_by)
VALUES
('premium membership (AUD/test)', 'PREMIUM-001', 'CUSTOMER', true, '2026-11-14 09:30:00.000000', '9999-12-31 23:59:59.000000', 'PERCENTAGE', 0, 5.00, 5000.00, 'AUD', 'WEEK', 1, '2026-11-30 09:00:00.000000', now(), 'system', now(), 'system'),
('gold membership (AUD/test)', 'GOLD-001', 'CUSTOMER', true, '2026-11-14 09:30:00.000000', '9999-12-31 23:59:59.000000', 'PERCENTAGE', 0, 3.50, 5000.00, 'AUD', 'DAY', 2, '2026-11-30 09:00:00.000000', now(), 'system', now(), 'system'),
('silver membership (AUD/test)', 'SILVER-001', 'CUSTOMER', true, '2026-11-14 09:30:00.000000', '9999-12-31 23:59:59.000000', 'PERCENTAGE', 0, 2.00, 5000.00, 'AUD', 'MONTH', 1, '2026-11-30 09:00:00.00000', now(), 'system', now(), 'system');
