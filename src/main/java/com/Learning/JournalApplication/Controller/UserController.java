package com.Learning.JournalApplication.Controller;


import com.Learning.JournalApplication.Entity.User;
import com.Learning.JournalApplication.service.EmailService;
import com.Learning.JournalApplication.service.KafkaProducerService;
import com.Learning.JournalApplication.service.UserEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/user")
@Tag(name = "User Management", description = "Endpoints for managing user accounts")
public class UserController {


    @Autowired
    private UserEntryService UserEntryService;

    @Autowired
    private EmailService EmailService;

    @Autowired
    private KafkaProducerService KafkaProducerService;



@GetMapping
@Operation(summary = "Get All Users", description = "Retrieve list of all registered users")
@ApiResponse(responseCode = "200", description = "Users retrieved successfully")
public List<User> getuser(){

    return UserEntryService.getAll();
}

@PostMapping
@Operation(summary = "Create User", description = "Register a new user and send welcome notification via Kafka")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "User created successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid user data or email already exists")
})
public ResponseEntity<?> createUser(@RequestBody User user) {
        try {
            User savedUser = UserEntryService.saveEntry(user);
            log.info("User {} saved successfully with email {}", savedUser.getUsername(), savedUser.getEmailID());

           // EmailService.SendMail(savedUser.getEmailID(),"Useraved","User saved succesfully");
            KafkaProducerService.sendMessage(savedUser.getEmailID() + "|" + savedUser.getUsername());
            return ResponseEntity.ok(savedUser);


        } catch (Exception e) {
            e.printStackTrace(); // prints error in console
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }




}
//controller---->service---->Repository