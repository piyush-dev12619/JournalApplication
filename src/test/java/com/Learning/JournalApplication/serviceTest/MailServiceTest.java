package com.Learning.JournalApplication.serviceTest;


import com.Learning.JournalApplication.service.EmailService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class MailServiceTest {

    @Autowired
    private EmailService EmailService;

    @Test
    public void TestEmail(){
        EmailService.SendMail("piyushkumar@newgensoft.com","Mail Tester","Hi this is test mail from springboot");
    }
}
