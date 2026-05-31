package com.Learning.JournalApplication.Controller;


import com.Learning.JournalApplication.Entity.User;
import com.Learning.JournalApplication.service.UserEntryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.http.HttpResponse;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private UserEntryService UserEntryService;

    @GetMapping("all_users")
    public ResponseEntity<List<User>> getallUser(){
      List<User>all= UserEntryService.getAll();

      if(all!=null && !all.isEmpty()){

          return new ResponseEntity<>(all, HttpStatus.OK);
      }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}


