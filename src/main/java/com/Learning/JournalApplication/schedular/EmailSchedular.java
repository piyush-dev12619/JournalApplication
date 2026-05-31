package com.Learning.JournalApplication.schedular;

import com.Learning.JournalApplication.Entity.User;
import com.Learning.JournalApplication.reposetry.UserReposetory;
import com.Learning.JournalApplication.reposetry.UserReposetoryImp;
import com.Learning.JournalApplication.service.EmailService;
import com.Learning.JournalApplication.service.UserEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailSchedular {

    @Autowired
    private EmailService EmailService;

    @Autowired
    private UserReposetoryImp UserReposetoryimp;

    @Scheduled(cron = "0 0 12 ? * MON")
    public void SentEmailAt5Sec(){

        List<User> user = UserReposetoryimp.getUser();
        EmailService.SendMail("piyushkumar@newgensoft.com","MailSchedular","Hi"+user+"This is your schedular mail");





    }
}
