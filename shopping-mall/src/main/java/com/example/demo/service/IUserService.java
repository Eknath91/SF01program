package com.example.demo.service;

import com.example.demo.entity.User;

public interface IUserService {
    User addNewUser(User user);
    User updateUser(Long id, User user);
    User login(User user);
    boolean logOut(Long id);
    void deleteUser(Long id);
}
