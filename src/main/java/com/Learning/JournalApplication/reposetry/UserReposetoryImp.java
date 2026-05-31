package com.Learning.JournalApplication.reposetry;

import com.Learning.JournalApplication.Entity.User;
import lombok.extern.java.Log;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.logging.Logger;

@Component
@Slf4j
public class UserReposetoryImp  {

@Autowired
private MongoTemplate MongoTemplate;

Query query=new Query();

    public List<User> getUser(){

      query.addCriteria(Criteria.where("username").is("piyush"));
       List<User>users= MongoTemplate.find(query, User.class);
        log.info("User Details is: "+users);
        return users;
    }
}
