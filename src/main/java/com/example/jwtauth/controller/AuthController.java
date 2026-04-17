package com.example.jwtauth.controller;

import com.example.jwtauth.security.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
public class AuthController {

 @PostMapping("/login")
 public Map<String,String> login(@RequestBody Map<String,String> user){
  String username = user.get("username");
  String token = JwtUtil.generateToken(username);
  return Map.of("token", token);
 }

 @GetMapping("/admin/add")
 public String addEmployee(){
  return "Admin added employee";
 }

 @GetMapping("/admin/delete")
 public String deleteEmployee(){
  return "Admin deleted employee";
 }

 @GetMapping("/employee/profile")
 public String profile(){
  return "Employee profile data";
 }
}
