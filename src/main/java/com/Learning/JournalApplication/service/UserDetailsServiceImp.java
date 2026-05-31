package com.Learning.JournalApplication.service;

import com.Learning.JournalApplication.Entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.Learning.JournalApplication.reposetry.UserReposetory;

import java.util.Optional;


@Service
public class UserDetailsServiceImp implements UserDetailsService {

    @Autowired
    private UserReposetory UserReposetory;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

        // Hardcoded user (for testing)
         Optional<User> userOptional = UserReposetory.findByUsername(username);

         if(userOptional.isEmpty()){
             throw new UsernameNotFoundException("User not found");
         }

         User user=userOptional.get();
        return org.springframework.security.core.userdetails.User.builder().username(user.getUsername()).password(user.getPassword()).roles("USER").build();

    }
}