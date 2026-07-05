package com.project.bus_2.services;

import com.project.bus_2.entities.User;
import com.project.bus_2.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public User assignRole(String userName, String role) {
        String normalised = role.toUpperCase().replace("ROLE_", "");
        User user = userRepository.findByUserName(userName)
                .orElseGet(() -> {
                    User u = new User();
                    u.setUserName(userName);
                    return u;
                });
        user.setRole(normalised);
        return userRepository.save(user);
    }

    public String getRoleForEmail(String email) {
        return userRepository.findByUserName(email).map(User::getRole).orElse("CUSTOMER");
    }

    public List<User> listAll() {
        return userRepository.findAll();
    }
}