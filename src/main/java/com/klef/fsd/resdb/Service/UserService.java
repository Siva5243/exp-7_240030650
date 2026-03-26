package com.klef.fsd.resdb.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsd.restdb.entity.User;             
import com.klef.resdb.repository.UserRepository; 

@Service
public class UserService {

    @Autowired
    private UserRepository userRepo;

    public User addUser(User user) {
        return userRepo.save(user);
    }

    public List<User> getAllUsers() {
        return userRepo.findAll();
    }

    public Optional<User> getUserById(Long id) {
        return userRepo.findById(id);
    }

    public User updateUser(Long id, User user) {
        user.setId(id);
        return userRepo.save(user);
    }

    public void deleteUser(Long id) {
        userRepo.deleteById(id);
    }

    public List<User> searchByName(String name) {
        return userRepo.findByNameContainingIgnoreCase(name);
    }
}