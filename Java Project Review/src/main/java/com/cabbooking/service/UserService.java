package com.cabbooking.service;

import com.cabbooking.entity.User;
import com.cabbooking.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;
    
    public User saveUser(User user) {
        return userRepository.save(user);
    }
    
    public Optional<User> findByEmail(String email) {
        return userRepository.findByEmail(email);
    }
    
    public List<User> findDrivers() {
        return userRepository.findByRole(User.Role.DRIVER);
    }
    
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }
    
    public boolean authenticateUser(String email, String password) {
        Optional<User> user = findByEmail(email);
        return user.isPresent() && user.get().getPassword().equals(password);
    }
}