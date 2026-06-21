-- ============================================
-- TMS 数据库表结构定义
-- @author yey
-- ============================================

CREATE DATABASE IF NOT EXISTS tms DEFAULT CHARSET utf8mb4;
USE tms;

-- -------------------------------------------
-- 用户表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_user (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(200) NOT NULL COMMENT '密码',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    status TINYINT DEFAULT 1 COMMENT '状态(1:启用 0:禁用)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人'
) COMMENT '用户表';

-- -------------------------------------------
-- 角色表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_role (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称',
    role_code VARCHAR(50) NOT NULL UNIQUE COMMENT '角色编码',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '角色表';

-- -------------------------------------------
-- 用户角色关联表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_user_role (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    user_id INT NOT NULL COMMENT '用户ID',
    role_id INT NOT NULL COMMENT '角色ID',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT '用户角色关联表';

-- -------------------------------------------
-- 司机表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_driver (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    driver_name VARCHAR(50) NOT NULL COMMENT '司机姓名',
    phone VARCHAR(20) COMMENT '联系电话',
    license_no VARCHAR(50) COMMENT '驾驶证号',
    vehicle_no VARCHAR(20) COMMENT '车牌号',
    status TINYINT DEFAULT 1 COMMENT '状态(1:空闲 0:禁用)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人'
) COMMENT '司机表';

-- -------------------------------------------
-- 订单表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_order (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    order_no VARCHAR(50) NOT NULL UNIQUE COMMENT '订单号',
    sender_name VARCHAR(50) COMMENT '发货人',
    sender_phone VARCHAR(20) COMMENT '发货人电话',
    sender_address VARCHAR(200) COMMENT '发货地址',
    receiver_name VARCHAR(50) COMMENT '收货人',
    receiver_phone VARCHAR(20) COMMENT '收货人电话',
    receiver_address VARCHAR(200) COMMENT '收货地址',
    goods_name VARCHAR(100) COMMENT '货物名称',
    weight DECIMAL(10,2) COMMENT '重量(kg)',
    volume DECIMAL(10,2) COMMENT '体积(m³)',
    status TINYINT DEFAULT 0 COMMENT '状态(0:待处理 1:已接单 2:运输中 3:已送达)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人'
) COMMENT '订单表';

-- -------------------------------------------
-- 订单明细表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_order_item (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    order_id INT NOT NULL COMMENT '订单ID',
    goods_name VARCHAR(100) COMMENT '商品名称',
    quantity INT COMMENT '数量',
    weight DECIMAL(10,2) COMMENT '重量(kg)',
    volume DECIMAL(10,2) COMMENT '体积(m³)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间'
) COMMENT '订单明细表';

-- -------------------------------------------
-- 物流记录表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_logistics_record (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    order_id INT NOT NULL COMMENT '订单ID',
    driver_id INT COMMENT '司机ID',
    action VARCHAR(20) COMMENT '物流动作',
    remark VARCHAR(500) COMMENT '备注',
    location VARCHAR(200) COMMENT '位置',
    status TINYINT DEFAULT 0 COMMENT '状态',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人'
) COMMENT '物流记录表';

-- -------------------------------------------
-- 站点表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_site (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    site_name VARCHAR(100) NOT NULL COMMENT '站点名称',
    site_code VARCHAR(50) NOT NULL UNIQUE COMMENT '站点编码',
    address VARCHAR(200) COMMENT '地址',
    contact_person VARCHAR(50) COMMENT '联系人',
    contact_phone VARCHAR(20) COMMENT '联系电话',
    status TINYINT DEFAULT 1 COMMENT '状态(1:启用 0:禁用)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人'
) COMMENT '站点表';

-- -------------------------------------------
-- 仓库表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_warehouse (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    warehouse_name VARCHAR(100) NOT NULL COMMENT '仓库名称',
    warehouse_code VARCHAR(50) NOT NULL UNIQUE COMMENT '仓库编码',
    site_id INT COMMENT '所属站点ID',
    address VARCHAR(200) COMMENT '地址',
    capacity DOUBLE COMMENT '容量',
    status TINYINT DEFAULT 1 COMMENT '状态(1:启用 0:禁用)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人'
) COMMENT '仓库表';

-- -------------------------------------------
-- 文件表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_file (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    original_file_name VARCHAR(200) COMMENT '原始文件名',
    storage_file_name VARCHAR(200) COMMENT '存储文件名',
    storage_prefix VARCHAR(100) COMMENT '存储路径前缀',
    module_name VARCHAR(50) COMMENT '模块名称',
    module_primary_key VARCHAR(50) COMMENT '模块主键',
    file_size BIGINT COMMENT '文件大小',
    content_type VARCHAR(100) COMMENT '文件类型',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    create_by VARCHAR(50) COMMENT '创建人',
    update_by VARCHAR(50) COMMENT '更新人'
) COMMENT '文件表';

-- -------------------------------------------
-- 应用凭证表
-- -------------------------------------------
CREATE TABLE IF NOT EXISTS base_app_credential (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键',
    app_id VARCHAR(50) NOT NULL UNIQUE COMMENT '应用ID',
    app_secret VARCHAR(200) NOT NULL COMMENT '应用密钥',
    app_name VARCHAR(100) COMMENT '应用名称',
    status TINYINT DEFAULT 1 COMMENT '状态(1:启用 0:禁用)',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间'
) COMMENT '应用凭证表';
