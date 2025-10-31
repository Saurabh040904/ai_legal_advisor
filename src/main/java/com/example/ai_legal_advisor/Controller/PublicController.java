package com.example.ai_legal_advisor.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.ai_legal_advisor.Model.User;
import com.example.ai_legal_advisor.Services.UserDetailsServiceImpls;
import com.example.ai_legal_advisor.Services.UserServices;
import com.example.ai_legal_advisor.Utilis.JwtUtil;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/public")
public class PublicController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserDetailsServiceImpls userDetailsService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private UserServices userService;

    // ...existing code...
    @PostMapping("/signup")
    public ResponseEntity<String> signup(@RequestBody User userData) {
        try {
            User saved = userService.saveNewUser(userData);
            return ResponseEntity.status(HttpStatus.CREATED).body("User created: " + saved.getUsername());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Signup failed: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody User user) {
        try{
            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));
            UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUsername());
            String jwt = jwtUtil.generateToken(userDetails.getUsername());
            return new ResponseEntity<>(jwt, HttpStatus.OK);
        } catch(Exception e){
            System.err.println("Exception occured while createAuthenticationToken: " + e.getMessage());
            return new ResponseEntity<>("Incorrect Username or Password", HttpStatus.BAD_REQUEST);
        }
    }
}
