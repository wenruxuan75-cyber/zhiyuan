-- 志愿填报系统数据库初始化脚本
-- 创建数据库
CREATE DATABASE IF NOT EXISTS zhiyuan DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE zhiyuan;

-- 用户表
DROP TABLE IF EXISTS sys_user;
CREATE TABLE sys_user (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    username VARCHAR(50) NOT NULL COMMENT '用户名',
    password VARCHAR(200) NOT NULL COMMENT '密码(BCrypt加密)',
    phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
    role VARCHAR(20) NOT NULL DEFAULT 'STUDENT' COMMENT '角色: STUDENT/ADMIN',
    subject_type VARCHAR(10) DEFAULT NULL COMMENT '科类: 物理/历史/文科/理科',
    score INT DEFAULT NULL COMMENT '高考分数',
    rank_num INT DEFAULT NULL COMMENT '全省位次',
    province VARCHAR(20) DEFAULT NULL COMMENT '所在省份',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 1启用 0禁用',
    deleted TINYINT NOT NULL DEFAULT 0 COMMENT '逻辑删除: 0未删除 1已删除',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 院校表
DROP TABLE IF EXISTS college;
CREATE TABLE college (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '院校ID',
    name VARCHAR(100) NOT NULL COMMENT '院校名称',
    province VARCHAR(20) DEFAULT NULL COMMENT '所属省份',
    level VARCHAR(20) DEFAULT NULL COMMENT '办学层次: 本科/专科',
    type VARCHAR(20) DEFAULT NULL COMMENT '办学类型: 公办/民办',
    description TEXT DEFAULT NULL COMMENT '院校简介',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='院校表';

-- 专业表
DROP TABLE IF EXISTS major;
CREATE TABLE major (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '专业ID',
    name VARCHAR(100) NOT NULL COMMENT '专业名称',
    college_id BIGINT NOT NULL COMMENT '所属院校ID',
    subject_type VARCHAR(10) DEFAULT NULL COMMENT '适配科类: 物理/历史/文理兼收',
    duration VARCHAR(10) DEFAULT NULL COMMENT '学制',
    tuition DECIMAL(10,2) DEFAULT NULL COMMENT '学费',
    subject_requirement VARCHAR(200) DEFAULT NULL COMMENT '选科要求',
    description TEXT DEFAULT NULL COMMENT '专业介绍',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_college_id (college_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='专业表';

-- 历年录取表
DROP TABLE IF EXISTS admission_record;
CREATE TABLE admission_record (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT 'ID',
    college_id BIGINT NOT NULL COMMENT '院校ID',
    major_id BIGINT NOT NULL COMMENT '专业ID',
    year INT NOT NULL COMMENT '录取年份',
    min_score INT DEFAULT NULL COMMENT '最低分数',
    min_rank INT DEFAULT NULL COMMENT '最低位次',
    enrollment INT DEFAULT NULL COMMENT '招生人数',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_college_major (college_id, major_id),
    KEY idx_year (year)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='历年录取表';

-- 考生志愿表
DROP TABLE IF EXISTS user_volunteer;
CREATE TABLE user_volunteer (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '志愿ID',
    user_id BIGINT NOT NULL COMMENT '用户ID',
    college_id BIGINT NOT NULL COMMENT '院校ID',
    major_id BIGINT NOT NULL COMMENT '专业ID',
    sort_num INT NOT NULL DEFAULT 0 COMMENT '志愿序号',
    volunteer_type VARCHAR(10) DEFAULT NULL COMMENT '志愿类型: 冲/稳/保',
    batch VARCHAR(20) DEFAULT NULL COMMENT '填报批次: 本科/专科',
    status TINYINT NOT NULL DEFAULT 0 COMMENT '状态: 0草稿 1已提交',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考生志愿表';

-- 系统配置表
DROP TABLE IF EXISTS sys_config;
CREATE TABLE sys_config (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '配置ID',
    config_key VARCHAR(100) NOT NULL COMMENT '配置键',
    config_value VARCHAR(500) NOT NULL COMMENT '配置值',
    config_desc VARCHAR(200) DEFAULT NULL COMMENT '配置说明',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (id),
    UNIQUE KEY uk_config_key (config_key)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统配置表';

-- 初始化管理员账号 (密码: admin123, BCrypt加密)
INSERT INTO sys_user (username, password, role, status) VALUES ('admin', '$2a$10$hwTmVfhkWbYMVAwx9g9qbuwLkiTUZqj7avQjxR1nuM0tEPm7z7ct.', 'ADMIN', 1);

-- 初始化系统配置
INSERT INTO sys_config (config_key, config_value, config_desc) VALUES ('max_volunteer_benke', '96', '本科最大志愿数');
INSERT INTO sys_config (config_key, config_value, config_desc) VALUES ('max_volunteer_zhuanke', '45', '专科最大志愿数');
INSERT INTO sys_config (config_key, config_value, config_desc) VALUES ('recommend_rush_ratio', '3', '冲刺比例');
INSERT INTO sys_config (config_key, config_value, config_desc) VALUES ('recommend_stable_ratio', '4', '稳妥比例');
INSERT INTO sys_config (config_key, config_value, config_desc) VALUES ('recommend_guarantee_ratio', '3', '保底比例');

-- 插入示例院校数据
INSERT INTO college (name, province, level, type, description) VALUES
('清华大学', '北京', '本科', '公办', '清华大学是中国著名高等学府，坐落于北京西北郊风景秀丽的清华园，是中国高层次人才培养和科学技术研究的重要基地。'),
('北京大学', '北京', '本科', '公办', '北京大学创办于1898年，初名京师大学堂，是中国第一所国立综合性大学，也是当时中国最高教育行政机关。'),
('中山大学', '广东', '本科', '公办', '中山大学由孙中山先生创办，有着一百多年办学传统，是中国南方科学研究、文化学术与人才培养的重镇。'),
('华南理工大学', '广东', '本科', '公办', '华南理工大学是直属教育部的全国重点大学，坐落在南方名城广州，占地面积约391万平方米。'),
('东莞理工学院', '广东', '本科', '公办', '东莞理工学院是东莞第一所普通本科院校，省市共建，以工为主，多学科协调发展。'),
('深圳职业技术学院', '广东', '专科', '公办', '深圳职业技术学院是国内最早独立举办高等职业技术教育的院校之一。');

-- 插入示例专业数据
INSERT INTO major (name, college_id, subject_type, duration, tuition, subject_requirement, description) VALUES
('计算机科学与技术', 1, '物理', '4', 5000.00, '物理+化学', '培养计算机科学与技术领域的高级专门人才'),
('软件工程', 1, '物理', '4', 5000.00, '物理+化学', '培养软件工程领域的高级专门人才'),
('人工智能', 2, '物理', '4', 5000.00, '物理+化学', '培养人工智能领域的高级专门人才'),
('临床医学', 2, '文理兼收', '5', 5500.00, '化学+生物', '培养临床医学领域的高级专门人才'),
('计算机科学与技术', 3, '物理', '4', 5500.00, '物理', '培养计算机科学与技术领域的高级专门人才'),
('软件工程', 4, '物理', '4', 5500.00, '物理', '培养软件工程领域的高级专门人才'),
('计算机科学与技术', 5, '物理', '4', 5000.00, '物理', '培养计算机科学与技术领域的高级专门人才'),
('软件工程', 5, '物理', '4', 5000.00, '物理', '培养软件工程领域的高级专门人才'),
('电子信息工程', 6, '物理', '3', 6000.00, '物理', '培养电子信息工程领域的高级技术技能人才');

-- 插入示例录取数据
INSERT INTO admission_record (college_id, major_id, year, min_score, min_rank, enrollment) VALUES
(1, 1, 2023, 680, 200, 50),
(1, 1, 2022, 675, 220, 48),
(1, 1, 2021, 670, 250, 45),
(1, 2, 2023, 678, 210, 40),
(1, 2, 2022, 673, 230, 38),
(1, 2, 2021, 668, 260, 35),
(2, 3, 2023, 670, 300, 30),
(2, 3, 2022, 665, 320, 28),
(2, 3, 2021, 660, 350, 25),
(2, 4, 2023, 665, 350, 60),
(2, 4, 2022, 660, 380, 55),
(2, 4, 2021, 655, 400, 50),
(3, 5, 2023, 610, 8000, 80),
(3, 5, 2022, 605, 8500, 75),
(3, 5, 2021, 600, 9000, 70),
(4, 6, 2023, 595, 12000, 90),
(4, 6, 2022, 590, 13000, 85),
(4, 6, 2021, 585, 14000, 80),
(5, 7, 2023, 510, 50000, 120),
(5, 7, 2022, 505, 52000, 110),
(5, 7, 2021, 500, 55000, 100),
(5, 8, 2023, 505, 55000, 100),
(5, 8, 2022, 500, 58000, 95),
(5, 8, 2021, 495, 60000, 90),
(6, 9, 2023, 420, 150000, 80),
(6, 9, 2022, 415, 155000, 75),
(6, 9, 2021, 410, 160000, 70);
