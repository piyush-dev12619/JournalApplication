package com.Learning.JournalApplication.serviceTest;


import com.Learning.JournalApplication.reposetry.UserReposetoryImp;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest

public class UserTestImp {

    @Autowired
    private UserReposetoryImp  UserReposetoryImp;

    @Test
    public void findUserName1(){
        // assertEquals(4,2+2);
        UserReposetoryImp.getUser();

    }
}
