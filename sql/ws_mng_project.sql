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

 Date: 20/11/2024 22:45:10
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for ws_mng_project
-- ----------------------------
DROP TABLE IF EXISTS `ws_mng_project`;
CREATE TABLE `ws_mng_project`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `gmt_create` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建日期',
  `gmt_modified` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改日期',
  `creator_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人id',
  `creator_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '创建人名称',
  `modifier_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '修改人id',
  `modifier_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '修改人名称',
  `project_name` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '项目名称',
  `project_no` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '项目号',
  `project_stage` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '项目阶段',
  `unit_no` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单元号',
  `unit_name` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单元名称',
  `project_type` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '项目类型',
  `monomer_no` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单体号',
  `monomer_name` varchar(256) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '单体名称',
  `owner_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人id',
  `owner_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '负责人名称',
  `owner_workday` decimal(18, 2) NULL DEFAULT NULL COMMENT '负责人工日',
  `map_maker_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '制图人id',
  `map_maker_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '制图人名称',
  `map_maker_workday` decimal(18, 2) NULL DEFAULT NULL COMMENT '制图人工日',
  `designer_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设计人id',
  `designer_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设计人名称',
  `designer_workday` decimal(18, 2) NULL DEFAULT NULL COMMENT '设计人工日',
  `proof_reader_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '校对人id',
  `proof_reader_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '校对人名称',
  `proof_reader_workday` decimal(18, 2) NULL DEFAULT NULL COMMENT '校对人工日',
  `reviewer_id` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人id',
  `reviewer_name` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核人名称',
  `reviewer_workday` decimal(18, 2) NULL DEFAULT NULL COMMENT '审核人工日',
  `total_workday` decimal(18, 2) NULL DEFAULT NULL COMMENT '总工日',
  `arrange_staff_time` timestamp NULL DEFAULT NULL COMMENT '人力安排时间',
  `quality_inspect_date` varchar(32) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '质检日期',
  `design_product_one` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设计成品1',
  `design_product_two` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设计成品2',
  `design_file` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '设计文件',
  `accept_commission_one` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '接收委托1',
  `accept_commission_two` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '接收委托2',
  `submit_commission_one` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '提出委托1',
  `submit_commission_two` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '提出委托2',
  `white_drawing` varchar(128) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '白图',
  `status` varchar(16) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '状态: PROCESSING|COMPLETED',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_project_no`(`project_no` ASC) USING BTREE,
  INDEX `idx_project_name`(`project_name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2054 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '给排水项目表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of ws_mng_project
-- ----------------------------
INSERT INTO `ws_mng_project` VALUES (2047, '2024-11-19 20:52:21', '2024-11-19 20:52:21', 'creator_id_1', 'creator_name_1', 'modifier_id_1', 'modifier_name_1', '项目1', 'P001', '阶段1', 'U001', '单元1', '类型A', 'M001', '单体1', '张三工号', '张三', 2.00, '李四工号', '李四', 2.00, '王五工号', '王五', 2.00, '赵六工号', '赵六', 2.00, '元七工号', '元七', 2.00, 10.00, '2024-01-29 00:00:00', '2024/01/29', '成品1', '成品2', '设计文件1', '委托1', '委托2', '提出委托1', '提出委托2', '白图1', 'PROCESSING');
INSERT INTO `ws_mng_project` VALUES (2053, '2024-11-19 20:54:26', '2024-11-19 22:09:56', 'creator_id_2', 'creator_name_2', 'modifier_id_2', 'modifier_name_2', '项目2', 'P002', '阶段2', 'U001', '单元1', '类型A', 'M001', '单体1', '李四工号', '李四', 2.00, '张三工号', '张三', 2.00, '赵六工号', '赵六', 2.00, '王五工号', '王五', 2.00, '元七工号', '元七', 2.00, 10.00, '2024-02-05 00:00:00', '2024/02/05', '成品1', '成品2', '设计文件1', '委托1', '委托2', '提出委托1', '提出委托2', '白图1', 'PROCESSING');

SET FOREIGN_KEY_CHECKS = 1;
