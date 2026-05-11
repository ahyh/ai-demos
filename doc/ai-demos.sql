CREATE TABLE `chat_session` (
	`id` BIGINT(19) NOT NULL COMMENT '数据id',
	`session_id` VARCHAR(32) NOT NULL COMMENT '会话id' COLLATE 'utf8_unicode_ci',
	`user_id` BIGINT(19) NOT NULL DEFAULT '0' COMMENT '用户id',
	`title` VARCHAR(100) NULL DEFAULT NULL COMMENT '会话标题' COLLATE 'utf8_unicode_ci',
	`create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
	`update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
	`creater` BIGINT(19) NOT NULL COMMENT '创建人',
	`updater` BIGINT(19) NOT NULL COMMENT '更新人',
	PRIMARY KEY (`id`) USING BTREE,
	INDEX `session_id_index` (`session_id`) USING BTREE,
	INDEX `user_id_index` (`user_id`) USING BTREE,
	INDEX `update_time_index` (`update_time`) USING BTREE
)
COMMENT='对话session'
ENGINE=InnoDB
;


CREATE TABLE `course` (
	`id` BIGINT(19) NOT NULL COMMENT '课程id',
	`course_name` VARCHAR(64) NOT NULL COMMENT '课程名称' COLLATE 'utf8_unicode_ci',
	`course_desc` VARCHAR(256) NOT NULL COMMENT '课程描述' COLLATE 'utf8_unicode_ci',
	`price` DECIMAL(20) NOT NULL COMMENT '价格',
	`create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
	`update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
	`creater` BIGINT(19) NOT NULL COMMENT '创建人',
	`updater` BIGINT(19) NOT NULL COMMENT '更新人',
	PRIMARY KEY (`id`) USING BTREE,
	INDEX `course_name_index` (`course_name`) USING BTREE,
	INDEX `update_time_index` (`update_time`) USING BTREE
)
COMMENT='课程'
ENGINE=INNODB
;