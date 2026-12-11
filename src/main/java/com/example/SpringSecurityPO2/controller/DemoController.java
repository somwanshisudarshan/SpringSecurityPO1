package com.example.SpringSecurityPO2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.security.Principal;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class DemoController {
    @GetMapping("/public/hello")
    public Map<String,String> hello(){
      return Map.of("Message" , "Spring Security is active");
    }

    @GetMapping("/profile")
    public Map<String,String> profile(Principal principal){
        return Map.of("login User" , principal.getName());
    }

    @GetMapping("/admin/report")
    public Map<String,String> report(Principal principal){
        return Map.of("report" , "Authorization is added");
    }
}

