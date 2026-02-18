package com.example.quickstartt.security;

import com.example.quickstartt.user.AppUser;
import com.example.quickstartt.user.AppUserRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class AppUserDetailsService implements UserDetailsService {

    private final AppUserRepository repo;

    public AppUserDetailsService(AppUserRepository repo) {
        this.repo = repo;
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        System.out.println("JWT EMAIL GELEN: " + email);
        AppUser u = repo.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + email));

        System.out.println("DB'DEN BULUNAN USER: " + u.getEmail());

        return User.withUsername(u.getEmail())
                .password(u.getPasswordHash())  // sende password_hash var
                .authorities("ROLE_" + u.getRole())// "USER"
                .build();
    }
}
