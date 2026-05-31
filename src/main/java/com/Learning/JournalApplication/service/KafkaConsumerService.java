package com.Learning.JournalApplication.service;

import com.Learning.JournalApplication.Controller.UserController;
import com.Learning.JournalApplication.Entity.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class KafkaConsumerService{

    @Autowired
    private EmailService EmailService;


        @KafkaListener(topics = "journal-topic", groupId = "journal-group")
        public void consume(String message) {

            System.out.println("Received Message: " + message);
            log.info("Received Message: " + message);

            String[] data = message.split("\\|");

            String email = data[0];
            String username = data[1];

EmailService.SendMail(email,"User Created",
        "Welcome " + username + "! Your account has been successfully created.");

log.info("Email sent to: " + email);
        }
    }

