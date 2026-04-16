package com.example.exp6.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AuthController {

 @PostMapping("/login")
 public Map<String,String> login(@RequestBody Map<String,String> user){

  String username=user.get("username");
  String password=user.get("password");

  if("user123".equals(username) && "password123".equals(password)){

   Map<String,String> response=new HashMap<>();
   response.put("token","sample-jwt-token");

   return response;
  }

  throw new RuntimeException("Invalid Login");
 }

 @GetMapping("/protected")
 public String protectedRoute(){
  return "Access granted to protected route";
 }

}