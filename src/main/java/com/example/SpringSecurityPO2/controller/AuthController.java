package com.example.SpringSecurityPO2.controller;

import com.example.SpringSecurityPO2.entity.AppUser;
import com.example.SpringSecurityPO2.entity.Role;
import com.example.SpringSecurityPO2.repo.AppUserRepo;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserRepo appUserRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AppUserRepo appUserRepo, PasswordEncoder passwordEncoder) {
        this.appUserRepo = appUserRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, String> register(@RequestBody RegisterRequest request){
        String email = request.email.toLowerCase();
        if(appUserRepo.existsByEmail(email)){
            throw new IllegalArgumentException("Email already register");
        }

        AppUser user = new AppUser();
        user.setName(request.name());
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(Role.USER);
        appUserRepo.save(user);

        return Map.of("Message","registration successful","eamil",email);
    }

    public record RegisterRequest(
            String name,
            String email,
            String password
    ){

    }
}
