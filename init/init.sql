-- MySQL dump 10.13  Distrib 8.4.7, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: cat_catcher
-- ------------------------------------------------------
-- Server version	8.4.7

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin`
--
CREATE DATABASE IF NOT EXISTS `cat_catcher` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE `cat_catcher`;

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `role_code` int NOT NULL COMMENT '角色代号',
  `username` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '123456' COMMENT '密码',
  `role` int NOT NULL DEFAULT '0' COMMENT '身份',
  `status` tinyint NOT NULL DEFAULT '0' COMMENT '0禁用，1启用',
  `avatar` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT 'https://ts3.tc.mm.bing.net/th/id/OIP-C\r\n.BaTVG1gAGyDZczd-kwb5kgAAAA?rs=1&pid=ImgDetMain&o=7&rm=3' COMMENT '头像地址',
  `last_login_in` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '最后登录时间',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=22 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='管理员表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES (1,3,'leon','1234',2,1,'https://img.3dmgame.com/uploads/images/news/20251222/1766369957_231454_jpg_r.jpg','2026-04-01 12:05:30','2026-04-01 12:05:30','2026-05-12 16:04:12'),(2,2,'chris','123456',0,1,'https://tse4-mm.cn.bing.net/th/id/OIP-C.ebS1u6_1upLeD31fb3DF0wHaEK?w=237&h=180&c=7&r=0&o=7&dpr=1.4&pid=1.7&rm=3','2026-04-18 10:32:48','2026-04-18 10:32:48','2026-09-10 08:21:51'),(3,4,'吉尔','1234',1,1,'https://ts3.tc.mm.bing.net/th/id/OIP-C\r\n.BaTVG1gAGyDZczd-kwb5kgAAAA?rs=1&pid=ImgDetMain&o=7&rm=3','2026-04-23 19:43:07','2026-04-23 19:43:07','2026-04-26 19:36:58'),(4,4,'ada','1234',0,1,'https://tse4-mm.cn.bing.net/th/id/OIP-C.6LivzocDl2qU0hrIEnt1hwHaDe?w=240&h=180&c=7&r=0&o=7&dpr=1.4&pid=1.7&rm=3','2026-04-23 19:43:27','2026-04-23 19:43:27','2026-09-10 08:21:44'),(7,2,'瑞贝卡','1234',0,1,'https://ts1.tc.mm.bing.net/th/id/R-C.1cdc1919169f707066edd2b69f2e0375?rik=AWUCcctjzGbY4w&pid=ImgRaw&r=0','2026-04-24 19:35:46','2026-04-24 19:35:46','2026-04-25 19:46:44'),(21,4,'guest','123456',1,1,'https://cdn2.thecatapi.com/images/a8b.jpg','2026-05-12 16:05:30','2026-05-12 16:05:30','2026-09-11 09:46:36');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `buy_rare_log`
--

DROP TABLE IF EXISTS `buy_rare_log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `buy_rare_log` (
  `user_id` bigint NOT NULL COMMENT '操作用户id',
  `operation_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '操作时间。',
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `des` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '操作描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=572823658033053698 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户抢购猫的记录';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `buy_rare_log`
--

LOCK TABLES `buy_rare_log` WRITE;
/*!40000 ALTER TABLE `buy_rare_log` DISABLE KEYS */;
INSERT INTO `buy_rare_log` VALUES (1,'2026-03-24 15:28:21',572823658033053697,'买入id为test的珍惜猫');
/*!40000 ALTER TABLE `buy_rare_log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cat`
--

DROP TABLE IF EXISTS `cat`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cat` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `user_id` bigint NOT NULL COMMENT '所属用户ID',
  `cat_id` varchar(50) NOT NULL COMMENT 'TheCatAPI返回的唯一ID，如 MjA4NDEyNw',
  `name` varchar(50) NOT NULL DEFAULT '无名氏' COMMENT '猫咪名字',
  `image_url` varchar(255) NOT NULL COMMENT '图片URL',
  `age` int NOT NULL DEFAULT '0' COMMENT '年龄（单位：月）',
  `favorability` int NOT NULL DEFAULT '0' COMMENT '好感度（0~100）',
  `favorability_level` varchar(20) NOT NULL DEFAULT '陌生' COMMENT '好感评级',
  `pet_count` int NOT NULL DEFAULT '0' COMMENT '摸摸次数',
  `walk_count` int NOT NULL DEFAULT '0' COMMENT '散步次数',
  `catch_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '抓到时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=535 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='猫咪表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cat`
--

LOCK TABLES `cat` WRITE;
/*!40000 ALTER TABLE `cat` DISABLE KEYS */;
INSERT INTO `cat` VALUES (83,2,'2342e11775992958109','猫和狗','https://cdn2.thecatapi.com/images/dhe.jpg',0,14,'陌生',18,4,'2026-02-23 20:33:10'),(92,2,'f9c3381776048489326','白无常','https://cdn2.thecatapi.com/images/3lc.jpg',0,0,'陌生',0,0,'2026-03-11 12:27:51'),(529,1,'1833c01776048649429','大野木','https://cdn2.thecatapi.com/images/a8b.jpg',0,0,'陌生',0,0,'2026-03-27 14:23:14'),(530,1,'351d561776050271588','pink','https://cdn2.thecatapi.com/images/7iv.jpg',0,1,'陌生',1,0,'2026-03-27 14:23:23'),(533,1,'2342e11775992958109','猫和狗','https://cdn2.thecatapi.com/images/dhe.jpg',0,14,'陌生',18,4,'2026-02-23 20:33:10'),(534,2,'351d561776050271588','pink','https://cdn2.thecatapi.com/images/7iv.jpg',0,1,'陌生',1,0,'2026-03-27 14:23:23');
/*!40000 ALTER TABLE `cat` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `cat_admin`
--

DROP TABLE IF EXISTS `cat_admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `cat_admin` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `cat_id` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '是否被管理员删除，1是，0否',
  `status` int NOT NULL DEFAULT '2' COMMENT '状态,0下架，1上架，2审核',
  `owner_number` bigint NOT NULL DEFAULT '0' COMMENT '被多少人拥有',
  `create_by` int NOT NULL COMMENT '由哪位管理员创建',
  `image_url` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `cat_admin`
--

LOCK TABLES `cat_admin` WRITE;
/*!40000 ALTER TABLE `cat_admin` DISABLE KEYS */;
INSERT INTO `cat_admin` VALUES (4,'猫和狗','2342e11775992958109',0,1,2,1,'https://cdn2.thecatapi.com/images/dhe.jpg','2026-04-12 19:22:38','2026-04-12 19:22:38'),(5,'白无常','f9c3381776048489326',0,1,1,1,'https://cdn2.thecatapi.com/images/3lc.jpg','2023-04-13 10:48:09','2026-04-13 10:48:09'),(6,'大野木','1833c01776048649429',0,1,1,1,'https://cdn2.thecatapi.com/images/a8b.jpg','2026-04-13 10:50:49','2026-04-13 10:50:49'),(7,'平克','351d561776050271588',0,1,2,1,'https://cdn2.thecatapi.com/images/7iv.jpg','2026-04-13 11:17:51','2026-04-13 11:17:51'),(8,'书包','e9cdd11776050283089',0,1,0,1,'https://cdn2.thecatapi.com/images/MTYxODczMw.jpg','2026-04-13 11:18:03','2026-04-13 11:18:03'),(9,'舔舌头','3066e81776050297392',0,1,0,1,'https://cdn2.thecatapi.com/images/sDns8AQGz.jpg','2026-04-13 11:18:17','2026-04-13 11:18:17'),(10,'洗澡','b2c96a1776050336194',0,1,0,1,'https://cdn2.thecatapi.com/images/92p.jpg','2026-04-13 11:18:56','2026-04-13 11:18:56'),(11,'双倍快乐','7c41721776050348236',0,2,0,1,'https://cdn2.thecatapi.com/images/ch0.jpg','2026-04-13 11:19:08','2026-04-13 11:19:08'),(12,'墩地','e1b0311776050356127',0,2,0,1,'https://cdn2.thecatapi.com/images/afd.gif','2026-04-13 11:19:16','2026-04-13 11:19:16'),(13,'三小只','c89eca1776050363480',0,2,0,1,'https://cdn2.thecatapi.com/images/9bf.jpg','2026-04-13 11:19:23','2026-04-13 11:19:23'),(14,'5/13测试','c888dc1778639275643',0,2,0,1,'xxx.com','2026-05-13 10:27:55','2026-05-13 10:27:55'),(15,'5/13测试2','7a84e91778652538789',0,2,0,1,'xxx.com','2026-05-13 14:08:58','2026-05-13 14:08:58');
/*!40000 ALTER TABLE `cat_admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `image`
--

DROP TABLE IF EXISTS `image`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `image` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `url` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL,
  `class_id` int NOT NULL COMMENT '相关的父类',
  `is_deleted` tinyint NOT NULL DEFAULT '0',
  `status` int NOT NULL DEFAULT '1' COMMENT '1正常 0禁用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `image`
--

LOCK TABLES `image` WRITE;
/*!40000 ALTER TABLE `image` DISABLE KEYS */;
INSERT INTO `image` VALUES (1,'changesuccess','https://tse4-mm.cn.bing.net/th/id/OIP-C.-gNNWVX-gwcfvHo10N_O9QHaE8?w=251&h=180&c=7&r=0&o=7&dpr=1.4&pid=1.7&rm=3',1,0,1,'2026-04-21 18:28:09','2026-05-13 16:00:36'),(2,'背景2','https://tse4-mm.cn.bing.net/th/id/OIP-C.7I1qw2Tmx1R9H2le49cErQHaE8?w=237&h=180&c=7&r=0&o=7&dpr=1.4&pid=1.7&rm=3',2,0,1,'2026-04-21 18:30:33','2026-04-22 13:46:16'),(3,'背景114514香','https://tse4-mm.cn.bing.net/th/id/OIP-C.jONLDVjxxCGnyYAAAokSFwHaEK?w=314&h=180&c=7&r=0&o=7&dpr=1.4&pid=1.7&rm=3',3,0,1,'2026-04-21 18:31:07','2026-04-22 14:18:04'),(4,'背景4','https://tse4-mm.cn.bing.net/th/id/OIP-C.6LivzocDl2qU0hrIEnt1hwHaDe?w=240&h=180&c=7&r=0&o=7&dpr=1.4&pid=1.7&rm=3',1,0,1,'2026-04-21 18:32:39','2026-04-21 18:32:39');
/*!40000 ALTER TABLE `image` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `image_category`
--

DROP TABLE IF EXISTS `image_category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `image_category` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '分类id',
  `name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `image_count` int NOT NULL DEFAULT '0' COMMENT '图片数量',
  `category_order` double NOT NULL COMMENT '第几位排名',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint NOT NULL DEFAULT '0' COMMENT '逻辑删除',
  PRIMARY KEY (`id`),
  UNIQUE KEY `id` (`id`),
  UNIQUE KEY `name` (`name`),
  UNIQUE KEY `category_order` (`category_order`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `image_category`
--

LOCK TABLES `image_category` WRITE;
/*!40000 ALTER TABLE `image_category` DISABLE KEYS */;
INSERT INTO `image_category` VALUES (1,'系统图库',0,1,'2026-04-19 15:36:21','2026-05-13 15:58:57',0),(2,'公告图片',1,4,'2026-04-19 19:28:12','2026-05-13 15:59:21',0),(3,'猫图片',0,5,'2026-04-19 19:55:24','2026-04-21 16:25:18',0),(4,'珍惜猫图片',0,3,'2026-04-19 19:55:34','2026-04-21 16:25:18',0),(5,'其他图片',0,9,'2026-04-19 19:55:51','2026-05-13 15:59:57',0),(6,'意义',0,2,'2026-04-20 19:50:27','2026-05-13 15:59:55',0),(10,'生化危机',0,7,'2026-04-25 10:58:42','2026-05-13 15:59:25',0),(12,'xiaom',0,8,'2026-05-13 15:58:46','2026-05-13 15:59:58',0);
/*!40000 ALTER TABLE `image_category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `menu`
--

DROP TABLE IF EXISTS `menu`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `menu` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '子菜单主键',
  `menu_name` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '菜单名',
  `parent_id` int NOT NULL COMMENT '对应父菜单id',
  `icon` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Setting' COMMENT '图标',
  `front_path` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT '/' COMMENT '子菜单路径',
  `permission_level` int NOT NULL DEFAULT '2' COMMENT '子菜单访问权限(从低到高0->1->2)',
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `status` int NOT NULL COMMENT '状态(0禁用1启动2审核3删除)',
  `description` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '子菜单描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=32 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `menu`
--

LOCK TABLES `menu` WRITE;
/*!40000 ALTER TABLE `menu` DISABLE KEYS */;
INSERT INTO `menu` VALUES (1,'普通猫管理',3,'','/cat/catList',0,'2026-04-08 08:11:07','2026-05-13 01:22:11',1,'123'),(2,'珍惜猫管理',3,'','/cat/rareCatList',2,'2026-04-08 08:11:56','2026-09-10 00:17:59',1,'123'),(3,'猫管理',0,'Watermelon','/',0,'2026-04-09 01:17:10','2026-05-13 01:22:06',1,'123'),(4,'主页',0,'HomeFilled','/',0,'2026-04-09 01:18:44','2026-05-13 01:21:29',1,'123'),(5,'用户管理',0,'User','/',0,'2026-04-11 05:59:00','2026-05-13 01:21:29',1,'123'),(6,'管理员管理',0,'UserFilled','/',0,'2026-04-11 06:02:25','2026-09-10 00:20:38',1,'123'),(7,'普通用户管理',5,'','/user/userList',2,'2026-04-11 06:06:20','2026-09-10 00:22:01',1,'123'),(8,'成员管理',6,'','/admin/adminList',0,'2026-04-11 06:07:41','2026-09-10 00:21:14',1,'123'),(9,'数据展板',4,'','/home/dashBoard',0,'2026-04-14 04:09:22','2026-09-10 00:19:20',1,'123'),(10,'日志管理',0,'Document','/',0,'2026-04-15 01:37:34','2026-09-10 00:17:59',1,'123'),(11,'管理员日志管理',10,'','/log/adminLog',2,'2026-04-15 01:38:38','2026-09-10 00:15:09',1,'123'),(12,'用户日志管理',10,'','/log/userLog',2,'2026-04-15 01:39:28','2026-09-10 00:17:59',1,'123'),(13,'系统设置',0,'Setting','/',0,'2026-04-15 01:40:37','2026-05-13 01:21:30',1,'123'),(14,'主题管理',13,'','/system/theme',2,'2026-04-15 01:41:15','2026-09-10 00:17:59',1,'123'),(15,'其他设置',0,'BottomRight','/',0,'2026-04-18 06:53:02','2026-05-13 01:21:34',1,'123'),(16,'图库管理',15,'','/other/image',0,'2026-04-18 06:55:42','2026-05-13 01:12:35',1,'123'),(17,'公告管理',15,'','/other/notice',0,'2026-04-23 02:43:29','2026-05-13 01:11:55',1,'123'),(18,'菜单管理',15,'','/other/menu',0,'2026-04-26 02:40:59','2026-09-10 00:19:20',1,'123'),(28,'角色管理',6,'','/admin/role',0,'2026-04-27 04:03:48','2026-09-10 00:19:20',1,'管理每个职位角色'),(29,'后台主页',4,'','/home/homePage',0,'2026-04-28 01:26:03','2026-05-13 01:11:58',1,'没什么东西的主页');
/*!40000 ALTER TABLE `menu` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `notice`
--

DROP TABLE IF EXISTS `notice`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `notice` (
  `id` int NOT NULL AUTO_INCREMENT,
  `title` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL,
  `content` varchar(512) COLLATE utf8mb4_unicode_ci NOT NULL,
  `create_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=27 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `notice`
--

LOCK TABLES `notice` WRITE;
/*!40000 ALTER TABLE `notice` DISABLE KEYS */;
INSERT INTO `notice` VALUES (1,'test01','1223','2026-04-23 03:27:41','2026-04-23 06:54:33',1),(2,'修改','修改','2026-04-23 03:27:50','2026-04-23 07:03:35',1),(3,'修改','修改','2026-04-23 03:28:19','2026-05-13 08:10:17',1),(4,'12','332','2026-04-23 03:42:40','2026-04-23 03:42:40',0),(5,'121','2112','2026-04-23 03:43:13','2026-04-28 02:32:48',1),(6,'12231','2331232','2026-04-23 03:43:13','2026-04-23 03:43:13',0),(7,'11','123','2026-04-23 03:43:13','2026-04-23 03:43:13',0),(8,'3fe','dewd','2026-04-23 03:43:13','2026-04-23 03:43:13',0),(9,'11','2233','2026-04-23 03:43:28','2026-04-25 06:33:59',1),(10,'谢谢','efef','2026-04-23 03:43:28','2026-04-26 02:59:17',1),(11,'apifox','apifoxapifox','2026-04-23 06:09:07','2026-04-25 06:34:00',1),(12,'currentNoticeId','23currentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeIdcurrentNoticeId','2026-04-23 06:21:59','2026-04-25 06:34:01',1),(13,'123','123','2026-04-24 08:02:46','2026-04-25 06:33:58',1),(14,'425','425','2026-04-25 06:26:45','2026-04-25 06:33:57',1),(15,'123','123','2026-04-25 06:33:05','2026-04-25 06:33:56',1),(16,'1333','23333','2026-04-25 06:33:49','2026-04-25 06:33:55',1),(17,'12212','12121212121212','2026-04-25 06:35:05','2026-04-25 11:47:36',1),(18,'11','2233','2026-04-25 10:23:43','2026-04-25 10:24:22',1),(19,'','','2026-04-25 11:47:59','2026-04-25 11:48:37',1),(20,'','','2026-04-25 11:48:33','2026-04-25 11:48:36',1),(21,'123','123','2026-04-25 11:49:40','2026-04-25 11:49:44',1),(22,'212','123','2026-04-25 11:49:48','2026-04-25 11:49:50',1),(23,'123','123','2026-04-25 12:12:13','2026-04-25 12:12:15',1),(24,'12','21','2026-04-26 02:59:22','2026-04-28 02:32:46',1),(25,'123','12344444444444444444444444444444444','2026-04-28 02:32:38','2026-04-28 02:32:45',1),(26,'apifox','apifox','2026-05-13 08:09:42','2026-05-13 08:09:42',0);
/*!40000 ALTER TABLE `notice` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `permission`
--

DROP TABLE IF EXISTS `permission`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `permission` (
  `rule_name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '名称',
  `http_method` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '请求方法',
  `permission_level` int NOT NULL DEFAULT '2' COMMENT '安保等级，0,1,2三级',
  `api_path` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '请求路径',
  `is_active` tinyint NOT NULL DEFAULT '1' COMMENT '0停用1启用',
  `description` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL COMMENT '描述',
  PRIMARY KEY (`rule_name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `permission`
--

LOCK TABLES `permission` WRITE;
/*!40000 ALTER TABLE `permission` DISABLE KEYS */;
INSERT INTO `permission` VALUES ('addAdmin,Post','Post',1,'/admin/addAdmin',1,'新增管理员'),('addCat,Post','Post',1,'/catAdmin/addCat',1,'添加猫接口'),('addMenu,Post','Post',2,'/menu/addMenu',1,'添加菜單'),('addNotice,Post','Post',0,'/notice/addNotice',1,'添加公告'),('addRole,Post','Post',2,'/role/addRole',1,'添加角色'),('changeAdminStatus,Post','Post',1,'/admin/changeAdminStatus/{id}',1,'修改管理员权限'),('changeCategoryList,Post','Post',1,'/imageCategory/changeCategoryList/{id}',1,'修改分类列表'),('changeImage,Post','Post',0,'/image/changeImage/{id}',1,'修改图片'),('changeMenu,Post','Post',2,'/menu/changeMenu/{id}',1,'添加菜單'),('changeMenuStatus,Post','Post',1,'/menu/changeMenuStatus/{id}',1,'修改菜单状态'),('changeNotice,Post','Post',0,'/notice/changeNotice/{id}',1,'修改公告'),('changePassword,Post','Post',0,'/admin/changePassword',1,'修改密码接口'),('changeRole,Post','Post',2,'/role/changeRole/{id}',1,'添加角色'),('changeRoleStatus,Post','Post',1,'/role/changeRoleStatus/{id}',1,'修改角色状态'),('deleteAdmin,Post','Post',1,'/admin/deleteAdmin/{id}',1,'删除管理员'),('deleteCategoryList,Post','Post',1,'/imageCategory/deleteCategoryList/{id}',1,'删除分类列表'),('deleteImage,Post','Post',0,'/image/deleteImage',1,'删除图片'),('deleteMenu,Post','Post',2,'/menu/deleteMenu/{id}',1,'删除菜单'),('deleteNotice,Post','Post',0,'/notice/deleteNotice/{id}',1,'删除公告'),('deleteRole,Post','Post',2,'/role/deleteRole/{id}',1,'删除角色'),('getAdminList,Get','Get',0,'/admin/getAdminList/{page}',1,'获取用户列表'),('getCategoryList,Get','Get',0,'/imageCategory/getCategoryList/{page}',1,'得到分类列表'),('getCategoryList,Post','Post',0,'/imageCategory/addCategoryList',1,'得到分类列表'),('getImageList,Get','Get',0,'/image/getImageList/{id}/{page}',1,'获取图像列表'),('getInfo,Get','Get',0,'/menu/getInfo',1,'获取信息接口'),('getMenuPage,Get','Get',0,'/menu/getMenuPage/{page}',1,'获取菜单'),('getNoticeList,Get','Get',0,'/notice/getNoticeList/{page}',1,'获取通知列表'),('getRolePage,Get','Get',0,'/role/getRolesPage/{page}',1,'获取角色'),('logout,Post','Post',0,'/admin/logout',1,'登出接口'),('modifyAdmin,Post','Post',1,'/admin/modifyAdmin/{id}',1,'修改管理员数据');
/*!40000 ALTER TABLE `permission` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rare_cat_admin`
--

DROP TABLE IF EXISTS `rare_cat_admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rare_cat_admin` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(255) NOT NULL DEFAULT '未命名' COMMENT '猫名字',
  `cat_id` varchar(255) DEFAULT NULL,
  `image_url` varchar(512) NOT NULL COMMENT '图标地址',
  `store` int NOT NULL DEFAULT '0' COMMENT '数量',
  `status` int NOT NULL DEFAULT '2' COMMENT '状态0下架1上架2审核3已删除',
  `create_by` int NOT NULL COMMENT '哪位管理员创建',
  `is_deleted` int NOT NULL DEFAULT '0' COMMENT '0没被删1被删除了',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `cat_id` (`cat_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='稀有猫表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rare_cat_admin`
--

LOCK TABLES `rare_cat_admin` WRITE;
/*!40000 ALTER TABLE `rare_cat_admin` DISABLE KEYS */;
INSERT INTO `rare_cat_admin` VALUES (1,'珍惜1','test','https://cdn2.thecatapi.com/images/cc0.jpg',12,1,1,0,'2026-04-13 12:18:02','2026-04-13 20:01:28'),(2,'珍惜2','test2','https://cdn2.thecatapi.com/images/cc0.jpg',11,2,1,0,'2026-04-14 19:31:31','2026-04-16 14:15:55'),(3,'珍惜3','test3','https://cdn2.thecatapi.com/images/cc0.jpg',11,0,1,0,'2026-04-14 19:31:31','2026-04-16 14:15:55'),(4,'珍惜4','test4','https://cdn2.thecatapi.com/images/cc0.jpg',11,1,1,0,'2026-04-14 19:31:31','2026-04-16 14:15:55');
/*!40000 ALTER TABLE `rare_cat_admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `rare_cat_order`
--

DROP TABLE IF EXISTS `rare_cat_order`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `rare_cat_order` (
  `order_id` bigint NOT NULL,
  `cat_id` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `user_id` int NOT NULL,
  PRIMARY KEY (`order_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `rare_cat_order`
--

LOCK TABLES `rare_cat_order` WRITE;
/*!40000 ALTER TABLE `rare_cat_order` DISABLE KEYS */;
INSERT INTO `rare_cat_order` VALUES (572823653738086404,'test',1);
/*!40000 ALTER TABLE `rare_cat_order` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `role`
--

DROP TABLE IF EXISTS `role`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `role` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
  `level` int NOT NULL DEFAULT '0' COMMENT '0一级，1二级，2三级',
  `is_deleted` tinyint NOT NULL DEFAULT '0',
  `status` int NOT NULL DEFAULT '1' COMMENT '1正常 0禁用',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `role`
--

LOCK TABLES `role` WRITE;
/*!40000 ALTER TABLE `role` DISABLE KEYS */;
INSERT INTO `role` VALUES (1,'CAT审核',1,0,1,'2026-04-24 11:09:07','2026-04-28 10:15:42'),(2,'超级管理员',1,0,1,'2026-04-24 11:10:27','2026-04-24 11:10:27'),(3,'Root管理员',2,0,1,'2026-04-24 11:10:40','2026-04-24 11:10:40'),(4,'运营',0,0,1,'2026-04-24 12:28:02','2026-04-24 12:28:02'),(7,'123',0,0,0,'2026-04-28 10:21:26','2026-04-28 10:21:26'),(8,'123',0,1,0,'2026-04-28 10:21:58','2026-04-28 10:27:09'),(9,'1234',0,0,0,'2026-04-28 10:22:42','2026-04-28 10:22:57'),(10,'12',0,1,1,'2026-04-28 10:26:59','2026-04-28 10:27:06');
/*!40000 ALTER TABLE `role` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `user` (
  `id` int NOT NULL AUTO_INCREMENT,
  `username` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `last_login_in` datetime DEFAULT CURRENT_TIMESTAMP,
  `phone` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL COMMENT '手机号',
  `image_url` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg' COMMENT '头像url',
  `create_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `update_time` datetime NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `status` int NOT NULL DEFAULT '1' COMMENT '0封禁1正常',
  `is_deleted` tinyint NOT NULL DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `user_pk` (`username`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `user`
--

LOCK TABLES `user` WRITE;
/*!40000 ALTER TABLE `user` DISABLE KEYS */;
INSERT INTO `user` VALUES (1,'ethan','123','2026-03-09 14:46:27','19709291876','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-13 14:48:59','2026-04-14 19:33:31',0,0),(2,'mia','123456','2026-03-09 14:46:39','15250631693','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-14 14:48:59','2026-04-14 19:31:52',1,1),(3,'jack','114514','2026-03-26 16:14:22','13773866036','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-14 14:48:59','2026-04-14 19:39:34',1,0),(4,'zoe','114514','2026-03-26 16:14:22','11451419198','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-14 14:48:59','2026-04-14 19:39:17',2,0),(5,'chirs','1919810','2026-03-26 16:14:22','13456789011','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-13 14:48:59','2026-04-13 14:48:59',1,0),(6,'lucas','123','2026-04-15 19:59:08','18765678765','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-15 19:59:25','2026-04-15 19:59:25',1,0),(7,'玛格丽特','1234','2026-04-15 19:59:39','17477474747','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-12 19:59:45','2026-04-15 20:03:36',1,0),(8,'joe','1212121','2026-04-15 19:59:55','18888888888','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-11 20:00:02','2026-04-15 20:03:36',1,0),(9,'mirada','12345','2026-04-15 20:01:42','19999999999','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-10 20:01:42','2026-04-15 20:03:36',1,0),(10,'karl','12345','2026-04-15 20:02:04','19939999999','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-10 20:02:04','2026-04-15 20:03:36',1,0),(11,'molo','1345','2026-04-15 20:02:21','19934999999','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-11 20:02:21','2026-04-15 20:03:36',1,0),(12,'dona','13456766','2026-04-15 20:02:35','19934979999','https://kimi-web-img.moonshot.cn/img/img.netbian.com/e0f98496dc40b6319d43b1061e66b28871a7eb4d.jpg','2026-04-09 20:02:35','2026-04-15 20:03:36',1,0);
/*!40000 ALTER TABLE `user` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-09-12  9:04:18
