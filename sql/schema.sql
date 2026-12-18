-- 教学工作量计算软件 —— 数据库初始化脚本（MySQL 8.x）
-- 依据论文 4.4 节与 MyBatis Mapper 整理
-- 注意：历史代码中密码为明文存储，后续版本将改为加盐哈希（见 README 重构路线图）

CREATE DATABASE IF NOT EXISTS `station`
  DEFAULT CHARACTER SET utf8mb4
  COLLATE utf8mb4_general_ci;

USE `station`;

-- 课程详细信息表
CREATE TABLE IF NOT EXISTS `course` (
  `sid`                     INT          NOT NULL COMMENT '课程代码（主键）',
  `opencoursename`          VARCHAR(255) NULL     COMMENT '开课单位/学院',
  `courseid`                VARCHAR(255) NULL     COMMENT '课程序号',
  `coursename`              VARCHAR(255) NULL     COMMENT '课程名称',
  `coursetype`              VARCHAR(255) NULL     COMMENT '课程类型',
  `teachername`             VARCHAR(255) NULL     COMMENT '授课教师',
  `classname`               VARCHAR(255) NULL     COMMENT '上课班级',
  `classpersonnumber`       VARCHAR(255) NULL     COMMENT '选课人数',
  `worktime`                VARCHAR(255) NULL     COMMENT '学时/计划周数',
  `worktimeinfact`          VARCHAR(255) NULL     COMMENT '学分',
  `concentratedordispersion` VARCHAR(255) NULL    COMMENT '集中/分散',
  `insideoroutside`         VARCHAR(255) NULL     COMMENT '校内/校外',
  `workside`                VARCHAR(255) NULL     COMMENT '教学地点',
  `isbase`                  VARCHAR(255) NULL     COMMENT '是否为实习基地',
  `note`                    VARCHAR(255) NULL     COMMENT '备注/时间',
  PRIMARY KEY (`sid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程详细信息表';

-- 管理员表
CREATE TABLE IF NOT EXISTS `admin` (
  `id`       INT          NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code`     VARCHAR(255) NULL     COMMENT '账号',
  `name`     VARCHAR(255) NULL     COMMENT '姓名',
  `type`     VARCHAR(255) NULL     COMMENT '用户类型 1学生 2教师 3管理员',
  `password` VARCHAR(255) NULL     COMMENT '密码',
  `isDelete` VARCHAR(255) NULL     COMMENT '是否有效 1有效 0无效',
  `gender`   VARCHAR(255) NULL     COMMENT '性别',
  `text`     VARCHAR(255) NULL     COMMENT '简介',
  `item`     VARCHAR(255) NULL     COMMENT '所属部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员用户表';

-- 学生表
CREATE TABLE IF NOT EXISTS `student` (
  `id`       INT          NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code`     VARCHAR(255) NULL     COMMENT '账号',
  `name`     VARCHAR(255) NULL     COMMENT '姓名',
  `type`     VARCHAR(255) NULL     COMMENT '用户类型 1学生 2教师 3管理员',
  `password` VARCHAR(255) NULL     COMMENT '密码',
  `isDelete` VARCHAR(255) NULL     COMMENT '是否有效 1有效 0无效',
  `gender`   VARCHAR(255) NULL     COMMENT '性别',
  `text`     VARCHAR(255) NULL     COMMENT '简介',
  `item`     VARCHAR(255) NULL     COMMENT '所属部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生用户表';

-- 教师表
CREATE TABLE IF NOT EXISTS `teacher` (
  `id`       INT          NOT NULL AUTO_INCREMENT COMMENT '主键',
  `code`     VARCHAR(255) NULL     COMMENT '账号',
  `name`     VARCHAR(255) NULL     COMMENT '姓名',
  `type`     VARCHAR(255) NULL     COMMENT '用户类型 1学生 2教师 3管理员',
  `password` VARCHAR(255) NULL     COMMENT '密码',
  `isDelete` VARCHAR(255) NULL     COMMENT '是否有效 1有效 0无效',
  `gender`   VARCHAR(255) NULL     COMMENT '性别',
  `text`     VARCHAR(255) NULL     COMMENT '简介',
  `item`     VARCHAR(255) NULL     COMMENT '所属部门',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教师用户表';

-- 初始化管理员账号（示例，首次登录后请立即修改密码）
-- 明文密码仅为兼容当前版本，后续引入 BCrypt 后改为哈希值
INSERT INTO `admin` (`code`, `name`, `type`, `password`, `isDelete`, `gender`, `text`, `item`)
SELECT 'admin', '系统管理员', '3', '123456', '1', '男', '系统管理员', '教务处'
WHERE NOT EXISTS (SELECT 1 FROM `admin` WHERE `code` = 'admin');