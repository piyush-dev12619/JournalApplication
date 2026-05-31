package com.Learning.JournalApplication.serviceTest;

import com.Learning.JournalApplication.service.UserEntryService;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.apache.coyote.http11.Constants.a;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Disabled
public class UserServiceTest {

    @Autowired
    private UserEntryService UserEntryService;

    @Disabled
    @Test
    public void findUserName(){
       // assertEquals(4,2+2);
        assertNotNull(UserEntryService.findbyname("admin"));

    }

    @ParameterizedTest
    @CsvSource(
            {
               "2,1,1",
               "3,1,1"
            }
    )

    public void test(int expected,int a,int b){

        assertEquals(expected,a+b);
    }
}
