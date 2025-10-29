package com.cabbooking.config;

import com.cabbooking.entity.User;
import com.cabbooking.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private UserService userService;

    @Override
    public void run(String... args) throws Exception {
        // Create sample admin user if not exists
        if (userService.findByEmail("admin@cabbook.com").isEmpty()) {
            User admin = new User("Admin User", "admin@cabbook.com", "admin123", "9999999999", User.Role.ADMIN);
            userService.saveUser(admin);
        }

        // Create sample driver if not exists
        if (userService.findByEmail("driver@cabbook.com").isEmpty()) {
            User driver = new User("John Driver", "driver@cabbook.com", "driver123", "8888888888", User.Role.DRIVER);
            userService.saveUser(driver);
        }

        // Create sample user if not exists
        if (userService.findByEmail("user@cabbook.com").isEmpty()) {
            User user = new User("Jane Customer", "user@cabbook.com", "user123", "7777777777", User.Role.USER);
            userService.saveUser(user);
        }
    }
}