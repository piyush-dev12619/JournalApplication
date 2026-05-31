package com.Learning.JournalApplication.Controller;


import com.Learning.JournalApplication.Entity.JournalEntry;
import com.Learning.JournalApplication.Entity.User;
import com.Learning.JournalApplication.reposetry.journalEntryReposetory;
import com.Learning.JournalApplication.service.JournalEntryService;
import com.Learning.JournalApplication.service.UserEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.net.http.HttpResponse;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/journal")
@Tag(name = "Journal Entry Management", description = "Authenticated endpoints for managing journal entries")
@SecurityRequirement(name = "JWT")
public class JournalEntryControllerv2 {


  @Autowired
  private JournalEntryService journalEntryService;

  @Autowired
  private UserEntryService UserEntryService;


//  @GetMapping
//  public List<JournalEntry> getAll(){
//    return journalEntryService.getAll();
//
//  }


  @PostMapping()
  @Operation(summary = "Create Journal Entry", description = "Create a new journal entry for the authenticated user")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "201", description = "Journal entry created successfully"),
      @ApiResponse(responseCode = "400", description = "Invalid journal entry data"),
      @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token missing or invalid")
  })
  public ResponseEntity<JournalEntry> createEntry(@RequestBody JournalEntry myEntry){

    try {

      myEntry.setDate(LocalDateTime.now());

      //Optional<User> user=UserEntryService.findbyname(username);
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

      String username = authentication.getName(); // logged-in user

      journalEntryService.saveEntry(myEntry,username);

      return new ResponseEntity<>(myEntry, HttpStatus.CREATED);
    } catch (Exception e) {
      throw new RuntimeException(e);
    }

  }

  @GetMapping()
  @Operation(summary = "Get All Journal Entries", description = "Retrieve all journal entries for the authenticated user")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Journal entries retrieved successfully"),
      @ApiResponse(responseCode = "404", description = "User not found"),
      @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token missing or invalid")
  })
  public ResponseEntity<?> getJournalByUsername() {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    String username = authentication.getName(); // logged-in user

    Optional<User> userOptional = UserEntryService.findbyname(username);

    if (userOptional.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
              .body("User not found");
    }

    return ResponseEntity.ok(userOptional.get().getJournalEntries());
  }


  @GetMapping("id/{myid}")
  @Operation(summary = "Get Journal Entry by ID", description = "Retrieve a specific journal entry for the authenticated user by entry ID")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Journal entry retrieved successfully"),
      @ApiResponse(responseCode = "404", description = "User or journal entry not found"),
      @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token missing or invalid")
  })
  public ResponseEntity<?> getJournalById(
      @PathVariable
      @Parameter(description = "Journal entry ID to retrieve")
      String myid) {
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

    String username = authentication.getName(); // logged-in user

    //Optional<User> user=UserEntryService.findbyname(username);
    Optional<User> userOptional = UserEntryService.findbyname(username);
    User user=userOptional.get();
    List<JournalEntry> entries = user.getJournalEntries()
            .stream()
            .filter(x -> x.getId().equals(myid))
            .collect(java.util.stream.Collectors.toList());

    if (userOptional.isEmpty()) {
      return ResponseEntity.status(HttpStatus.NOT_FOUND)
              .body("User not found");
    }

    return ResponseEntity.ok(userOptional.get().getJournalEntries());
  }

  @DeleteMapping("id/{username}/{myId}")
  @Operation(summary = "Delete Journal Entry", description = "Delete a specific journal entry by ID for the given username")
  @ApiResponses(value = {
      @ApiResponse(responseCode = "200", description = "Journal entry deleted successfully"),
      @ApiResponse(responseCode = "404", description = "Journal entry not found"),
      @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token missing or invalid")
  })
  public boolean deleteJournalEntrybyId(
      @PathVariable 
      @Parameter(description = "Journal entry ID to delete")
      String myId,
      @PathVariable 
      @Parameter(description = "Username of entry owner")
      String username){

    journalEntryService.deldeteByid(myId,username);



    return true;
  }


}
//controller---->service---->Repository