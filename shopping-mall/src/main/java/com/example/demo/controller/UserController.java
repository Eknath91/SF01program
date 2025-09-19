package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.User;
import com.example.demo.service.IUserService;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private IUserService userService;

    // CREATE
    @PostMapping
    public User createUser(@RequestBody User user) {
        return userService.addNewUser(user);
    }

    // READ
    @GetMapping("/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.updateUser(id, new User()); // mistake? no fix below
    }

    // UPDATE
    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user) {
        return userService.updateUser(id, user);
    }

    // LOGIN
    @PostMapping("/login")
    public User login(@RequestBody User user) {
        return userService.login(user);
    }

    // LOGOUT
    @PostMapping("/logout/{id}")
    public boolean logout(@PathVariable Long id) {
        return userService.logOut(id);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}
