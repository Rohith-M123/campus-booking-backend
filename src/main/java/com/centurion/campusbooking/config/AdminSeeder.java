package com.centurion.campusbooking.config;

import com.centurion.campusbooking.entity.Role;
import com.centurion.campusbooking.entity.User;
import com.centurion.campusbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class AdminSeeder implements CommandLineRunner {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {
        String adminEmail = "admin@cutm.ac.in";
        Optional<User> existingAdmin = userRepository.findByEmail(adminEmail);

        if (existingAdmin.isPresent()) {
            User user = existingAdmin.get();
            user.setRole(Role.ADMIN);
            user.setStatus(User.Status.ACTIVE);
            user.setPassword(passwordEncoder.encode("password"));
            userRepository.save(user);
            System.out.println("Admin user updated: " + adminEmail);
        } else {
            User user = new User();
            user.setName("System Administrator");
            user.setEmail(adminEmail);
            user.setPassword(passwordEncoder.encode("password"));
            user.setRole(Role.ADMIN);
            user.setStatus(User.Status.ACTIVE);
            userRepository.save(user);
            System.out.println("Admin user created: " + adminEmail);
        }

        // Seed Student Coordinator
        String coordEmail = "coord@cutm.ac.in";
        if (userRepository.findByEmail(coordEmail).isEmpty()) {
            User user = new User();
            user.setName("Student Team");
            user.setEmail(coordEmail);
            user.setPassword(passwordEncoder.encode("password"));
            user.setRole(Role.COORDINATOR);
            user.setStatus(User.Status.ACTIVE);
            userRepository.save(user);
            System.out.println("Coordinator user created: " + coordEmail);
        }

        // Seed Faculty
        String facultyEmail = "sarah.w@cutm.ac.in";
        if (userRepository.findByEmail(facultyEmail).isEmpty()) {
            User user = new User();
            user.setName("Dr. Sarah Wilson");
            user.setEmail(facultyEmail);
            user.setPassword(passwordEncoder.encode("password"));
            user.setRole(Role.FACULTY);
            user.setStatus(User.Status.ACTIVE);
            userRepository.save(user);
            System.out.println("Faculty user created: " + facultyEmail);
        }
    }
}
