package com.saas.main.config;

import com.saas.main.modules.users.models.User;
import com.saas.main.modules.users.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        String adminEmail = "admin@saas.com";
        
        if (userRepository.findByEmail(adminEmail).isEmpty()) {
            User admin = new User();
            // admin.setId(UUID.randomUUID()); // Let Hibernate generate it
            admin.setName("Super Admin");
            admin.setEmail(adminEmail);
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setRole(User.Role.SUPER_ADMIN);

            userRepository.save(admin);
            System.out.println("✅ Default Super Admin created: " + adminEmail);
        }
    }
}
