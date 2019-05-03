package com.wss.task;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.test.context.junit4.SpringRunner;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.io.File;

@RunWith(SpringRunner.class)
@SpringBootTest
public class Springboot1400TaskApplicationTests {

	@Autowired
	JavaMailSender mailSender;

	@Test
	public void contextLoads() {
		SimpleMailMessage message = new SimpleMailMessage();
		//邮件设置
		message.setSubject("通知:今晚开会");
		message.setText("今晚7:30开会");

		message.setTo("3045805635@qq.com");
		message.setFrom("981086665@qq.com");

		mailSender.send(message);
	}

	@Test
	public void TEST02() throws MessagingException {

		//创建一个复杂的消息邮件
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true);

		//邮件设置
		helper.setSubject("通知:今晚开会");
		helper.setText("<b style=''color:red>谢清照</b>");

		helper.setTo("3045805635@qq.com");
		helper.setFrom("981086665@qq.com");

		//上传文件
		helper.addAttachment("aab.jpg",new File("E:\\U盘复刻\\8.其他\\图片\\aab.jpg"));
		helper.addAttachment("2.jpg",new File("E:\\U盘复刻\\8.其他\\图片\\aae.gif"));

		mailSender.send(mimeMessage);
	}

}
