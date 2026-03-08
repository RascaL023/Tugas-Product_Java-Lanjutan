package com.waras.email_service.service.implement;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.waras.email_service.dto.mapper.EmailMapper;
import com.waras.email_service.dto.request.EmailRequest;
import com.waras.email_service.dto.response.EmailResponse;
import com.waras.email_service.service.EmailService;


@Service
public class EmailServiceImplement implements EmailService {
    
    @Value("${smtp.host}")
    private String smtpHost;

    @Value("${smtp.port}")
    private String smtpPort;

    @Override
    public EmailResponse sendEmail(EmailRequest request) throws Exception {
        try {
            InternetAddress[] senderEmailWithoutName = InternetAddress.parse(request.getSenderEmail());

            Properties properties = new Properties();
            properties.put("mail.smtp.auth", "true");
            properties.put("mail.smtp.starttls.enable", "true");
            properties.put("mail.smtp.host", smtpHost);
            properties.put("mail.smtp.port", smtpPort);

            Session session = Session.getInstance(
                properties,
                new javax.mail.Authenticator() {
                    @Override
                    protected PasswordAuthentication getPasswordAuthentication() {
                        return new javax.mail.PasswordAuthentication(
                            senderEmailWithoutName[0].getAddress(),
                            request.getSenderPassword()
                        );
                    }
                }
            );

            try {
                LocalDateTime localDateTime = LocalDateTime.now();
                DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
                String formattedDateTime = localDateTime.format(dateTimeFormatter);

                Message message = new MimeMessage(session);

                message.setFrom(new InternetAddress(request.getSenderEmail()));

                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(request.getReceiverTo()));

                String bcc = request.getReceiverBcc();
                if (bcc != null && bcc != "") {
                    message.setRecipients(Message.RecipientType.BCC, InternetAddress.parse(bcc));
                }

                String cc = request.getReceiverCc();
                if (cc != null && cc != "") {
                    message.setRecipients(Message.RecipientType.CC, InternetAddress.parse(cc));
                }

                message.setSubject(request.getSubject() + " - " + formattedDateTime);

                MimeBodyPart messageBodyPart = new MimeBodyPart();
                messageBodyPart.setContent(
                    request.getBody(),
                    "text/html; charset=utf-8"
                );

                Multipart multipart = new MimeMultipart();
                multipart.addBodyPart(messageBodyPart);

                message.setContent(multipart);

                Transport.send(message);
            } catch (MessagingException e) {
                e.printStackTrace();
                throw new RuntimeException(e);
            }
        } catch (Exception e) {
            e.printStackTrace();
            throw new Exception(e);
        }

        return EmailMapper.toResponse(request);
    } 
}

