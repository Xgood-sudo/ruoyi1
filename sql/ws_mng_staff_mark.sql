/*
 Navicat MySQL Dump SQL

 Source Server         : Dataset
 Source Server Type    : MySQL
 Source Server Version : 80400 (8.4.0)
 Source Host           : localhost:3306
 Source Schema         : ruoyi

 Target Server Type    : MySQL
 Target Server Version : 80400 (8.4.0)
 File Encoding         : 65001

 Date: 20/11/2024 22:45:30
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for ws_mng_staff_mark
-- ----------------------------
DROP TABLE IF EXISTS `ws_mng_staff_mark`;
CREATE TABLE `ws_mng_staff_mark`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `gmt_create` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建日期',
  `gmt_modified` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改日期',
  `creator_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '打分人ID',
  `creator_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '打分人名称',
  `project_id` bigint NOT NULL COMMENT '项目ID',
  `project_name` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '项目名称',
  `staff_id` bigint NOT NULL COMMENT '待评分人ID',
  `staff_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '待评分人名称',
  `score` decimal(18, 2) NOT NULL COMMENT '分值',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_project_id_staff_id_creator_id`(`project_id` ASC, `staff_id` ASC, `creator_id` ASC) USING BTREE COMMENT '项目ID+待评人ID+打分人ID 组合唯一'
) ENGINE = InnoDB AUTO_INCREMENT = 1011 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '员工评分表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ws_mng_staff_mark
-- ----------------------------
INSERT INTO `ws_mng_staff_mark` VALUES (1001, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '张三工号', '张三', 1, '项目1', 1001, '李四', 8.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1002, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '李四工号', '李四', 2, '项目1', 1002, '张三', 9.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1003, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '王五工号', '王五', 1, '项目1', 1001, '李四', 7.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1004, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '赵六工号', '赵六', 1, '项目1', 1001, '李四', 6.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1005, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '元七工号', '元七', 1, '项目1', 1001, '李四', 9.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1006, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '张三工号', '张三', 2, '项目2', 1001, '李四', 9.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1007, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '王五工号', '王五', 2, '项目2', 1001, '李四', 6.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1008, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '赵六工号', '赵六', 2, '项目2', 1001, '李四', 6.00);
INSERT INTO `ws_mng_staff_mark` VALUES (1009, '2024-11-19 20:58:39', '2024-11-19 20:58:39', '元七工号', '元七', 2, '项目2', 1001, '李四', 8.00);

SET FOREIGN_KEY_CHECKS = 1;
