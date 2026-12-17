package com.swftcoin.infrastructure.utils;

import cn.hutool.extra.mail.MailUtil;
import com.sun.mail.util.MailSSLSocketFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.util.StringUtils;

import javax.activation.DataHandler;
import javax.activation.DataSource;
import javax.mail.*;
import javax.mail.internet.*;
import javax.mail.util.ByteArrayDataSource;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.util.*;

public class EmailUtils {


    public static void main(String[] args) {
        List<String> to = new ArrayList();
        to.add("982541479@qq.com");
        String send = MailUtil.send(to, "test", "test", false);
        System.out.println(send);

    }


    public static void sendInnerEmail(String title, String content, List<String> to) throws Exception {
        String send = MailUtil.send(to, title, content, false);
    }

    /**
     * 发送用户邮件相关
     * @param title
     * @param content
     * @param emailList
     * @param method
     * @param protocol
     * @param host
     * @param port
     * @param account
     * @param pass
     * @param sendName
     * @param ssl
     * @return
     * @throws Exception
     */
    public static boolean send(String title,
                               String content,
                               List<String> emailList,
                               String method,
                               String protocol,
                               String host,
                               String port,
                               String account,
                               String pass,
                               String sendName,
                               boolean ssl) throws Exception {

        boolean flag = false;
        Properties prop = new Properties();
        // 协议
        prop.setProperty("mail.transport.protocol", protocol);
        // 服务器
        prop.setProperty("mail.smtp.host", host);
        // 端口
        prop.setProperty("mail.smtp.port", port);
        // 使用smtp身份验证
        prop.setProperty("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", true);
        // 使用SSL，企业邮箱必需！
        // 开启安全协议
        MailSSLSocketFactory sf = null;
        sf = new MailSSLSocketFactory();
        sf.setTrustAllHosts(true);

        prop.put("mail.smtp.ssl.enable", ssl);
        prop.put("mail.smtp.ssl.socketFactory", sf);
        //modify by 郑明亮 2018年9月7日13:49:15 这里使用getInstance，不使用getDefaultInstance
        Session session = Session.getInstance(prop, new MyAuthenricator(account, pass));
        session.setDebug(true);
        // modify by 郑明亮2018年12月4日16:21:52 修改发送多人邮件方式
        InternetAddress[] addresses = new InternetAddress[emailList.size()];
        for (int i = 0; i < emailList.size(); i++) {
            addresses[i] = new InternetAddress(emailList.get(i));
        }
        MimeMessage mimeMessage = new MimeMessage(session);
        // 发件人
        // mimeMessage.setFrom(new InternetAddress(account,"")); //可以设置发件人的别名
        if(!StringUtils.isEmpty(sendName)){
            mimeMessage.setFrom(new InternetAddress(account,sendName)); // 设置发件人的别名
        } else {
            mimeMessage.setFrom(new InternetAddress(account)); // 如果不需要就省略
        }
        // 收件人
        mimeMessage.addRecipients(Message.RecipientType.TO,addresses);
        // 主题
        mimeMessage.setSubject(title);
        // 时间
        mimeMessage.setSentDate(new Date());
        // 容器类，可以包含多个MimeBodyPart对象
        Multipart mp = new MimeMultipart();

        // MimeBodyPart可以包装文本，图片，附件
        MimeBodyPart body = new MimeBodyPart();
        // HTML正文
        body.setContent(content, "text/html; charset=UTF-8");
        mp.addBodyPart(body);

        mimeMessage.setContent(mp);
        // 仅仅发送文本
        mimeMessage.saveChanges();
        Transport.send(mimeMessage);
        flag = true;
        return flag;
    }

    public static boolean sendFile(String title,
                                String content,
                                List<String> emailList,
                                String method,
                                String protocol,
                                String host,
                                String port,
                                String account,
                                String pass,
                                String sendName,
                                boolean ssl,
                                InputStream is, String fileName, String fileType) throws Exception {

        boolean flag = false;
        Properties prop = new Properties();
        // 协议
        prop.setProperty("mail.transport.protocol", protocol);
        // 服务器
        prop.setProperty("mail.smtp.host", host);
        // 端口
        prop.setProperty("mail.smtp.port", port);
        // 使用smtp身份验证
        prop.setProperty("mail.smtp.auth", "true");
        // 使用SSL，企业邮箱必需！
        // 开启安全协议
        MailSSLSocketFactory sf = null;
        sf = new MailSSLSocketFactory();
        sf.setTrustAllHosts(true);
        prop.put("mail.smtp.ssl.enable", ssl);
        prop.put("mail.smtp.ssl.socketFactory", sf);
        Session session = Session.getInstance(prop, new MyAuthenricator(account, pass));
        session.setDebug(true);

        DataSource source  = new ByteArrayDataSource(is, fileType);
        // 修改发送多人邮件方式
        InternetAddress[] addresses = new InternetAddress[emailList.size()];
        for (int i = 0; i < emailList.size(); i++) {
            addresses[i] = new InternetAddress(emailList.get(i));
        }

        MimeMessage mimeMessage = new MimeMessage(session);
        // 发件人
        // mimeMessage.setFrom(new InternetAddress(account,"XXX")); //可以设置发件人的别名
//        mimeMessage.setFrom(new InternetAddress(account)); // 如果不需要就省略
        if(!StringUtils.isEmpty(sendName)){
            mimeMessage.setFrom(new InternetAddress(account,sendName)); // 设置发件人的别名
        } else {
            mimeMessage.setFrom(new InternetAddress(account)); // 如果不需要就省略
        }
        // 收件人
        mimeMessage.addRecipients(Message.RecipientType.TO, addresses);
        // 主题
        mimeMessage.setSubject(title);
        // 时间
        mimeMessage.setSentDate(new Date());
        // 容器类，可以包含多个MimeBodyPart对象
        Multipart mp = new MimeMultipart();

        // MimeBodyPart可以包装文本，图片，附件
        MimeBodyPart body = new MimeBodyPart();

        // HTML正文
        body.setContent(content, "text/html; charset=UTF-8");
        mp.addBodyPart(body);

            //添加图片&附件
        body = new MimeBodyPart();
        body.setDataHandler(new DataHandler(source));
        body.setFileName(MimeUtility.encodeText(fileName,"GBK",null));
        mp.addBodyPart(body);

        //设置邮件内容
        mimeMessage.setContent(mp);

        //仅仅发送文本
        //mimeMessage.setText(content);
        mimeMessage.saveChanges();
        Transport.send(mimeMessage);
        flag = true;
        return flag;
    }
}
