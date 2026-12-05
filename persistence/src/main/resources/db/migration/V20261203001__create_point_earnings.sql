CREATE TABLE IF NOT EXISTS `point_earnings`
(
    id                      BIGINT UNSIGNED     NOT NULL AUTO_INCREMENT    PRIMARY  KEY,
    member_id               BIGINT UNSIGNED     NOT NULL COMMENT 'Member ID',
    processing_task_id      BIGINT UNSIGNED     NOT NULL COMMENT 'Processing task ID',
    earning_type            VARCHAR(32)         NOT NULL COMMENT 'Point earning type (MEMBERSHIP, ...)',
    point_template_id       BIGINT UNSIGNED     NOT NULL COMMENT 'Point template ID',
    issuance_type           VARCHAR(32)         NOT NULL COMMENT 'Point issuance type (PERCENTAGE, FIXED)',
    percentage              DECIMAL(5,2)        NULL COMMENT 'Percentage of points earned (when PERCENTAGE)',
    amount                  DECIMAL(15, 2)      NOT NULL COMMENT 'Amount of points earned (when FIXED)',
    max_amount              DECIMAL(15, 2)      NOT NULL COMMENT 'Maximum amount of points earned',
    currency                CHAR(3)             NOT NULL COMMENT 'Currency type (AUD)',
    created_at              DATETIME(6)         NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at              DATETIME(6)         NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX ix_pte_processingtaskid ON point_earnings (processing_task_id);
