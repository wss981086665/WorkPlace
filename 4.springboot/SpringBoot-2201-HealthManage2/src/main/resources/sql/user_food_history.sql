/*数据库重新排序命令*/
-- alter table user_food_history AUTO_INCREMENT=1;

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for user_food_history
-- ----------------------------
DROP TABLE IF EXISTS `user_food_history`;
CREATE TABLE `user_food_history` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `userId` int(11) DEFAULT NULL,
  `foodId` int(11) DEFAULT NULL,
  `foodQuantity` int(11) DEFAULT NULL,
  `collectDate` VARCHAR (50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=1 DEFAULT CHARSET=utf8;
