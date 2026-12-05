CREATE TABLE IF NOT EXISTS `processing_tasks`
(
    id                      BIGINT UNSIGNED     NOT NULL AUTO_INCREMENT    PRIMARY  KEY,
    status                  VARCHAR(32)         NOT NULL COMMENT 'task status (INIT, COMPLETE, FAILED)',
    task_type               VARCHAR(32)         NOT NULL COMMENT 'task type (EARN_MEMBERSHIP_POINTS, ...)',
    started_at              DATETIME(6)         NULL COMMENT 'task started timestamp in UTC',
    payment_event_id        BIGINT UNSIGNED     NOT NULL COMMENT 'payment event ID',
    created_at              DATETIME(6)         NOT NULL DEFAULT CURRENT_TIMESTAMP(6),
    created_by              VARCHAR(30)         NOT NULL COMMENT 'creator',
    updated_at              DATETIME(6)         NULL DEFAULT CURRENT_TIMESTAMP(6) ON UPDATE CURRENT_TIMESTAMP(6),
    updated_by              VARCHAR(30)         NULL COMMENT 'updater'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

CREATE INDEX uk_pt_paymenteventid_tasktype ON processing_tasks (payment_event_id, task_type);
