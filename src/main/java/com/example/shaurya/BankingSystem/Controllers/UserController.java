package com.example.shaurya.BankingSystem.Controllers;

import com.example.shaurya.BankingSystem.Entities.User;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.sql.Connection;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final com.example.shaurya.BankingSystem.Service.UserService userService;

    public UserController(com.example.shaurya.BankingSystem.Service.UserService userService) {
        this.userService = userService;

    }

    @PostMapping("/resister")
    public ResponseEntity<?> resisterUser(@RequestBody User user) {
        boolean userResisterd = userService.registerNewUser(user);
        if (userResisterd) {

            return ResponseEntity.status(201).body("User registered successfully");
        } else {
            return ResponseEntity.status(500).body("User registered successfully");
        }
    }

    @GetMapping("/{userID}")
    public ResponseEntity<?> lookUpIfUserIsThere(@PathVariable int userID) {
        List<User> users = userService.getAllUsers();
        for (User user : users) {
            if (user.getUserID() == userID) {
                return ResponseEntity.status(200).body(user);

            }
        }
        return ResponseEntity.status(404).body("User not found");
    }
}