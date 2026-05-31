package com.Learning.JournalApplication.Controller;


import com.Learning.JournalApplication.Entity.User;
import com.Learning.JournalApplication.Utility.JwtUtil;
import com.Learning.JournalApplication.service.UserDetailsServiceImp;
import com.Learning.JournalApplication.service.UserEntryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/public")
@Tag(name = "Authentication", description = "Public endpoints for user authentication and health checks")
public class PublicControllernew {

@Autowired
private UserEntryService UserEntryService;

@Autowired
private AuthenticationManager AuthenticationManager;

@Autowired
private UserDetailsServiceImp UserDetailsServiceImp;

@Autowired
private JwtUtil JwtUtil;


@GetMapping("health_Check")
@Operation(summary = "Health Check", description = "Check if the application is running and healthy")
@ApiResponse(responseCode = "200", description = "Application is healthy - returns 'Ok'")
public String healthCheck(){
    return "Ok";
}

@PostMapping("/signup")
@Operation(summary = "User Signup", description = "Register a new user account")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "User registered successfully"),
    @ApiResponse(responseCode = "400", description = "Invalid user data")
})
public void signup(@RequestBody User user){
    UserEntryService.savenewEntry(user);
}

@PostMapping("/login")
@Operation(summary = "User Login", description = "Authenticate user and return JWT token")
@ApiResponses(value = {
    @ApiResponse(responseCode = "200", description = "Login successful - returns JWT token"),
    @ApiResponse(responseCode = "401", description = "Invalid username or password")
})
public ResponseEntity<String> login(@RequestBody User user){

    try {
        Authentication authenticate = AuthenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
        UserDetails UserDetails = UserDetailsServiceImp.loadUserByUsername(user.getUsername());
        String token = JwtUtil.generateToken(UserDetails.getUsername());
        return ResponseEntity.ok(token);
    }

    catch (Exception e) {
        throw new RuntimeException(e);
    }

    }
}

