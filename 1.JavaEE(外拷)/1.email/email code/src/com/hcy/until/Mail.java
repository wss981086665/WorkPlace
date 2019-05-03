package com.hcy.until;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;
import java.util.Properties;

import javax.mail.Address;
import javax.mail.Message;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.AddressException;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * @classname:Mail
 * @description:邮件群发核心类
 * @author 简单DI年华
 * @date 2017.8.3
 */
public class Mail extends HttpServlet {

	@Override
	protected void service(HttpServletRequest request, HttpServletResponse respones)
			throws ServletException, IOException {
		try {
			PrintWriter pw = respones.getWriter();
			// 设置字符编码集
			request.setCharacterEncoding("utf-8");
			respones.setCharacterEncoding("utf-8");
			// 接收前端传递的数据
			// 收件人
			String name = request.getParameter("m-name");
			// 主题
			String top = request.getParameter("m-topci");
			// 正文
			String con = request.getParameter("m-con");

			// 用户名
			String username = "775656764@qq.com";
			// 密码
			String password = "xsmihiesxyoibfgg";

			// 发送邮件 邮件群发协议
			Properties props = new Properties();// 用来读取邮箱的配置文件
			props.put("mail.transport.protocol", "smtp"); // 邮件的传输协议
			props.put("mail.host", "smtp.qq.com");// 设置主机
			props.put("mail.smtp.auth", true);// 密码验证
			final String smtpPort = "465";
			props.setProperty("mail.smtp.port", smtpPort);
			props.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
			props.setProperty("mail.smtp.socketFactory.fallback", "false");
			props.setProperty("mail.smtp.socketFactory.port", smtpPort);
			// 创建一个邮箱
			Session session = Session.getInstance(props); // 会话 传入配置文件
			MimeMessage ms = new MimeMessage(session);
			session.setDebug(true);
			// 设置邮箱的来源
			Address toAddress;
			toAddress = new InternetAddress(username);

			// 设置邮件来源
			ms.setFrom(toAddress);
			// 邮件的接收者 多人 TO - 收件人；CC - 抄送人；BCC - 暗送人。
			ms.setRecipients(Message.RecipientType.TO, name);
			ms.setSubject(top);// 主题
			// ms.setText(con);// 内容
			ms.setContent(con, "text/html;charset=UTF-8");
			ms.saveChanges();// 保存

			// 创建发送工具
			Transport ts = session.getTransport();

			ts.connect(username, password);
			ts.sendMessage(ms, ms.getAllRecipients());
			ts.close();

			pw.print("<script>alert('send ok !');</script>");
			pw.close();

		} catch (Exception e) {

			e.printStackTrace();
		}
	}

}
