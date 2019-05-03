package com.email.demo;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Properties;
import javax.mail.Address;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.Message.RecipientType;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class mail extends HttpServlet {
    public mail() {
    }

    protected void service(HttpServletRequest request, HttpServletResponse respones) throws ServletException, IOException {
        try {
            request.setCharacterEncoding("utf-8");
            respones.setCharacterEncoding("utf-8");
            
            String name = request.getParameter("m-name");
            String top = request.getParameter("m-topci");
            String con = request.getParameter("m-con");
            
            String username = "981086665@qq.com";
            String password = "bgtqukvxqdambfhi";
            
            //创建资源文件
            Properties props = new Properties();
            props.put("mail.transport.protocol", "smtp");       //设置需要用smtp方式发送邮件
            props.put("mail.host", "smtp.qq.com");              //设定邮箱类别
            props.put("mail.smtp.auth", true);
            
            props.setProperty("mail.smtp.port", "465");         //设置端口号
            props.setProperty("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
            props.setProperty("mail.smtp.socketFactory.fallback", "false");
            props.setProperty("mail.smtp.socketFactory.port", "465");
            
            //创建载入资源的载体
            Session session = Session.getInstance(props);
            session.setDebug(true);
                       
            Address fromAddress = new InternetAddress(username);
            
            //创建消息的模板-->载入之前写入的属性
            MimeMessage ms = new MimeMessage(session);
            
            ms.setFrom(fromAddress);            
            ms.setRecipients(RecipientType.TO, name);
            ms.setSubject(top);
            ms.setContent(con, "text/html;charset=UTF-8");
            ms.saveChanges();
            
            //创建连接
            Transport ts = session.getTransport();
            ts.connect(username, password);
            ts.sendMessage(ms, ms.getAllRecipients());
            ts.close();
            PrintWriter pw = respones.getWriter();
            pw.print("<script>alert('send ok !');</script>");
            pw.close();
        } catch (Exception var15) {
            var15.printStackTrace();
        }

    }
}
