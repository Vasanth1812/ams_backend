package com.bbots.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bbots.model.User;
import com.bbots.service.UserService;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping
    public List<User> getAllUsers() {
        return service.getAllUsers();
    }

    @GetMapping("/{userscd}")
    public User getUser(@PathVariable String userscd) {
        return service.getUserById(userscd);
    }

    @PostMapping
    public void createUser(@RequestBody User user) {
        service.createUser(user);
    }

    @PutMapping
    public void updateUser(@RequestBody User user) {
        service.updateUser(user);
    }

    @DeleteMapping("/{userscd}")
    public void deleteUser(@PathVariable String userscd) {
        service.deleteUser(userscd);
    }
}
