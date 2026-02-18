package com.example.quickstartt.admin;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/admin/ping")
    public String ping(){
        return "admin ok";
    }

    @GetMapping("/debug/auth")
    public String auth(Authentication auth) {
        if (auth == null) return "NO_AUTH";
        return "name=" + auth.getName() + " authorities=" + auth.getAuthorities();
    }
}
