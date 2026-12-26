CREATE TABLE IF NOT EXISTS `payment_events`
(
    id                      BIGINT UNSIGNED     NOT NULL AUTO_INCREMENT    PRIMARY  KEY,
    producer_event_id       BIGINT UNSIGNED     NOT NULL COMMENT 'event ID from producer service',
    topic                   VARCHAR(255)        NOT NULL COMMENT 'event topic',
    kafka_partition         INT                 NULL     COMMENT 'kafka partition',
    kafka_offset            BIGINT UNSIGNED     NULL     COMMENT 'kafka offset',
    event_record_at         DATETIME(3)         NULL     COMMENT 'record timestamp in UTC (kafka, rabboitmq)',
    status                  VARCHAR(32)         NOT NULL COMMENT 'event status (INIT, STORED, FAILED)',
    event_type              VARCHAR(32)         NOT NULL COMMENT 'event type (PAYMENT_COMPLETED, PAYMENT_CANCELED)',
    payment_id              BIGINT UNSIGNED     NOT NULL COMMENT 'payment ID',
    member_id               BIGINT UNSIGNED     NOT NULL COMMENT 'member ID',
    order_id                BIGINT UNSIGNED     NOT NULL COMMENT 'order ID',
    ext_order_no            VARCHAR(64)         NOT NULL COMMENT 'external order number',
    service_type            VARCHAR(32)         NOT NULL COMMENT 'app service type',
    payment_type            VARCHAR(32)         NOT NULL COMMENT 'payment type',
    payment_status          VARCHAR(32)         NOT NULL COMMENT 'payment status',
    pay_amount              DECIMAL(15, 2)      NOT NULL COMMENT 'actual payment amount through pg',
    point_amount            DECIMAL(15, 2)      NOT NULL COMMENT 'point payment amount used',
    currency                CHAR(3)             NOT NULL COMMENT 'currency type (AUD)',
    payment_method_type     VARCHAR(32)         NOT NULL COMMENT 'payment method (CARD)',
    ext_pay_provider        VARCHAR(32)         NOT NULL COMMENT 'external pay provider',
    pay_completed_at        DATETIME(6)         NULL     COMMENT 'pay completed at',
    created_at              DATETIME(6)         NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    updated_at              DATETIME(6)         NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE UNIQUE INDEX uk_pe_producereventid ON payment_events (producer_event_id);
