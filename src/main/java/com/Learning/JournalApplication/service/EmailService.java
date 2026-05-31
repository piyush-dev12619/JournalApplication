package com.Learning.JournalApplication.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class EmailService {

    @Autowired
    private JavaMailSender JavaMailSender;

     public void SendMail(String to,String subject,String body){

        try {
            SimpleMailMessage mail=new SimpleMailMessage();
            mail.setTo(to);
            mail.setSubject(subject);
            mail.setText(body);
            JavaMailSender.send(mail);


        } catch (Exception e) {
            log.error("Error in sending Email: "+e);
        }

    }
}
