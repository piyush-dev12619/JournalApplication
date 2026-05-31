package com.Learning.JournalApplication.reposetry;

import com.Learning.JournalApplication.Entity.User;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface UserReposetory extends MongoRepository<User,String> {
    Optional<User> findByUsername(String username);

    //Optional<User> findByUsername(String username);
}



