package com.example.SpringSecurityPO2.config;

import com.example.SpringSecurityPO2.entity.AppUser;
import com.example.SpringSecurityPO2.repo.AppUserRepo;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final AppUserRepo appUserRepo;

    public CustomUserDetailsService(AppUserRepo appUserRepo) {
        this.appUserRepo = appUserRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
      AppUser appUser = appUserRepo.findByEmail(email.toLowerCase().trim()).orElseThrow(()-> new UsernameNotFoundException("User not Found"));

        return User.withUsername(appUser.getEmail().trim())
                .password(appUser.getPassword())
                .roles(appUser.getRole().name())
                .disabled(!appUser.isEnabled())
                .build();
    }
}
