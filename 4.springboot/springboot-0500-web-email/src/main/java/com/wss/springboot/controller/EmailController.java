package com.wss.springboot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.mail.Address;
import javax.mail.Message.RecipientType;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;

@Controller
public class EmailController extends HttpServlet {

    @PostMapping("/user/email")
    protected void service(@RequestParam("name") String name,
                           @RequestParam("topic") String topic,
                           @RequestParam("con") String con,
                           HttpServletRequest request,
                           HttpServletResponse response) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("utf-8");
            response.setCharacterEncoding("utf-8");

            String username = "981086665@qq.com";
            String password = "rwjgtntlreutbbfi";

            Properties props = new Properties();
            props.put("mail.transport.protocol", "smtp");       //设置需要用smtp方式发送邮件
            props.put("mail.host", "smtp.qq.com");              //设定邮箱类别
            props.put("mail.smtp.auth", true);

            props.setProperty("mail.smtp.port", "465");         //设置端口号
            props.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.setProperty("mail.smtp.socketFactory.fallback", "false");
            props.setProperty("mail.smtp.socketFactory.port", "465");

            Session session = Session.getInstance(props);
            session.setDebug(true);

            Address fromAddress = new InternetAddress(username);

            MimeMessage msg = new MimeMessage(session);
            msg.setFrom(fromAddress);
            msg.setRecipients(RecipientType.TO, name);
            msg.setSubject(topic);
            msg.setContent(con, "text/html;charset=UTF-8");
            msg.saveChanges();

            Transport ts = session.getTransport();
            ts.connect(username, password);
            ts.sendMessage(msg, msg.getAllRecipients());
            ts.close();
            PrintWriter pw = response.getWriter();
            pw.print("<script>alert('send ok !');</script>");
            System.out.println("发送成功...............");
            pw.close();
        } catch (Exception var15) {
            var15.printStackTrace();
        }
    }
}
