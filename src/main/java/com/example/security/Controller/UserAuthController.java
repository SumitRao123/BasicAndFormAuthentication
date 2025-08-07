package com.example.security.Controller;


import com.example.security.Entity.UserAuthEntity;
import com.example.security.service.UserAuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class UserAuthController {

  @Autowired
  UserAuthService userAuthService;

  @Autowired
  PasswordEncoder passwordEncoder;

  @GetMapping("/get")
  public   String hello(){
       return "Hello";
  }
  @PostMapping("/register")
  public ResponseEntity<String> register(@RequestBody UserAuthEntity userAuthEntity){
     userAuthEntity.setPassword(passwordEncoder.encode(userAuthEntity.getPassword()));
     userAuthService.saveUserAuth(userAuthEntity);

    return ResponseEntity.ok("User Registered Successfully");
  }

}
