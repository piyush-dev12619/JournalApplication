package com.Learning.JournalApplication.service;

import com.Learning.JournalApplication.Entity.User;
import com.Learning.JournalApplication.reposetry.UserReposetory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Slf4j
@Component
public class UserEntryService {

private static final PasswordEncoder PasswordEncoder=new BCryptPasswordEncoder();

@Autowired
    private UserReposetory UserReposetory;


     public User saveEntry(User user){

         try {
             user.setRoles(Arrays.asList("USER"));
             //UserReposetory.save(user);
             // UserReposetory.save(user);
             user.setPassword(PasswordEncoder.encode(user.getPassword()));
             log.info("User create successfulluy");
             return UserReposetory.save(user);
         } catch (Exception e) {
             log.error("Error occured for {}:",user.getUsername(),e);
             throw new RuntimeException(e);
         }


     }




    public void savenewEntry(User user){

        //UserReposetory.save(user);
        UserReposetory.save(user);
    }

     public List<User> getAll(){

         return UserReposetory.findAll();


     }

     public Optional<User> findbyname(String username){
         return UserReposetory.findByUsername(username);

     }

     public void deldeteByid(String id){

         UserReposetory.deleteById(id);
     }



}



//controller---->service---->Repository