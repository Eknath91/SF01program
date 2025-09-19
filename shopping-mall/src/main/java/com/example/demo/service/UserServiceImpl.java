package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.User;
import com.example.demo.repository.IUserRepository;

@Service
public class UserServiceImpl implements IUserService {

    @Autowired
    private IUserRepository userRepository;

    @Override
    public User addNewUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User updateUser(Long id, User user) {
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        existing.setName(user.getName());
        existing.setType(user.getType());
        existing.setPassword(user.getPassword());
        return userRepository.save(existing);
    }

    @Override
    public User login(User user) {
        return userRepository.findByNameAndPassword(user.getName(), user.getPassword());
    }

    @Override
    public boolean logOut(Long id) {
        // In a real-world app, you’d handle session/token here
        return userRepository.existsById(id);
    }

    @Override
    public void deleteUser(Long id) {
        if (userRepository.existsById(id)) {
            userRepository.deleteById(id);
        } else {
            throw new RuntimeException("User not found with id: " + id);
        }
    }
}
