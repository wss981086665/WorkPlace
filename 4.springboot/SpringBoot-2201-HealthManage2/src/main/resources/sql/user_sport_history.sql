/*数据库重新排序命令  alter table user_sport_history AUTO_INCREMENT=1;*/
-- alter table user_sport_history AUTO_INCREMENT=1;

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for user_sport_history
-- ----------------------------
DROP TABLE IF EXISTS `user_sport_history`;
CREATE TABLE `user_sport_history` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `userId` int(11) DEFAULT NULL,
  `sportId` int(11) DEFAULT NULL,
  `sportTime` int(11) DEFAULT NULL,
  `collectDate` VARCHAR (50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;
