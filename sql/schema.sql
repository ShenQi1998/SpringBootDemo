-- ==============================
-- User 建表脚本
-- 数据库: Stock
-- ==============================

DROP TABLE IF EXISTS `user`;

CREATE TABLE `user` (
    `id`            BIGINT          NOT NULL AUTO_INCREMENT  COMMENT '主键ID',
    `name`          VARCHAR(50)     NOT NULL                 COMMENT '姓名',
    `age`           INT             DEFAULT NULL             COMMENT '年龄',
    `state`         TINYINT         NOT NULL DEFAULT 1       COMMENT '状态: 0-禁用, 1-启用',
    `password`      VARCHAR(255)    NOT NULL                 COMMENT '密码',
    `address`       VARCHAR(255)    DEFAULT NULL             COMMENT '地址',
    `create_date`   DATETIME        NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (`id`),
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户表';
