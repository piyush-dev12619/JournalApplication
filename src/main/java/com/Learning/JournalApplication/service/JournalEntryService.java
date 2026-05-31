package com.Learning.JournalApplication.service;

import com.Learning.JournalApplication.Entity.JournalEntry;
import com.Learning.JournalApplication.Entity.User;
import com.Learning.JournalApplication.reposetry.UserReposetory;
import com.Learning.JournalApplication.reposetry.journalEntryReposetory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;


@Component
@Service
public class JournalEntryService {



@Autowired
    private journalEntryReposetory journalEntryReposetory;

@Autowired
private UserEntryService UserEntryService;

    @Autowired
    private EmailService EmailService;

    @Autowired
    private UserReposetory Usereposetory;

@Transactional
     public void saveEntry(JournalEntry journalEntry, String username){

    try {

        Optional<User> user=Usereposetory.findByUsername(username);
        String emailID = user.get().getEmailID();
        String userName= user.get().getUsername();
        JournalEntry saved= journalEntryReposetory.save(journalEntry);
        user.get().getJournalEntries().add(saved);
        UserEntryService.saveEntry(user.get());
        EmailService.SendMail(emailID,"Journal Entry","Hi" + userName+ "Journal Entry saved succesfully");

    } catch (Exception e) {
        throw new RuntimeException(e);
    }
     }

     public List<JournalEntry> getAll(){

         return journalEntryReposetory.findAll();


     }

     public Optional<JournalEntry> findbyId(String id){
         return journalEntryReposetory.findById(id);

     }

     public void deldeteByid(String id, String username){

         Optional<User> user=Usereposetory.findByUsername(username);
         user.get().getJournalEntries().removeIf(x->x.getId().equals(id));
           UserEntryService.saveEntry(user.get());
          journalEntryReposetory.deleteById(id);
     }

}


//controller---->service---->Repository