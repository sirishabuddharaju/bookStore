package com.example.demo.serviceimpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String text) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setFrom("sirishabuddharaju2003@gmail.com");   // sender
        message.setTo(to);                              // receiver
        message.setSubject(subject);                    // subject
        message.setText(text);                          // body

        mailSender.send(message);
        System.out.println(" Email sent successfully at midnight!");
    }
}
