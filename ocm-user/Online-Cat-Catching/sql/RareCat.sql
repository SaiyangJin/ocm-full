CREATE TABLE `rarecat` (
  `id` varchar(255) NOT NULL COMMENT '主键猫id',
  `name` varchar(255) NOT NULL DEFAULT '未命名' COMMENT '猫名字',
  `url` varchar(255) NOT NULL DEFAULT '' COMMENT '图片链接',
  `store` int NOT NULL DEFAULT '0' COMMENT '数量',
  `begin_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '开始时间',
  `end_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '结束时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='稀有猫表'