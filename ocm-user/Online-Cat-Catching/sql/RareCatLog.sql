CREATE TABLE `buy_rare_log` (
  `user_id` bigint NOT NULL COMMENT '操作用户id',
  `operation_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间。',
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `des` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '操作描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=572823658033053698 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户抢购猫的记录'








