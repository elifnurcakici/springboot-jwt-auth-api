package com.example.quickstartt.config;
import com.example.quickstartt.user.AppUser;
import com.example.quickstartt.user.AppUserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class AdminSeeder implements CommandLineRunner {
    private final AppUserRepository repo;
    private final PasswordEncoder encoder;

    public AdminSeeder(AppUserRepository repo,PasswordEncoder encoder){
        this.repo = repo;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args){
        String email = "admin@admin.com";
        String password = "admin123";

        repo.findByEmail(email).ifPresentOrElse(

                // USER VARSA
                user -> {
                    if (!"ADMIN".equals(user.getRole())) {
                        user.setRole("ADMIN");
                        repo.save(user);
                        System.out.println("✅ Admin role updated: " + email);
                    } else {
                        System.out.println("ℹ️ Admin already exists");
                    }
                },

                // USER YOKSA OLUŞTUR
                () -> {
                    AppUser admin = new AppUser();
                    admin.setEmail(email);
                    admin.setPasswordHash(encoder.encode(password));
                    admin.setRole("ADMIN");

                    repo.save(admin);
                    System.out.println("🔥 Admin created: admin@admin.com / admin123");
                }
        );

    }

}
