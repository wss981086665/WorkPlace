/*数据库重新排序命令  alter table user_index AUTO_INCREMENT=1;*/
-- alter table user_index AUTO_INCREMENT=1;

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for user_index
-- ----------------------------
DROP TABLE IF EXISTS `user_index`;
CREATE TABLE `user_index` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `userId` int(255) DEFAULT NULL,
  `indexType` int(50) DEFAULT NULL,
  `indexContent` int(50) DEFAULT NULL,
  `collectDate` VARCHAR (50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;
