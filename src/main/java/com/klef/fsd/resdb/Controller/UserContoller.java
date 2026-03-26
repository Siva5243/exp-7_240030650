package com.klef.fsd.resdb.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsd.restdb.entity.User; 
import com.klef.fsd.resdb.Service.UserService;

@RestController
@RequestMapping("/users")
public class UserContoller {

    @Autowired
    private UserService service;

    @PostMapping
    public ResponseEntity<?> addUser(@RequestBody User user) {
        return ResponseEntity.status(201).body(service.addUser(user));
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll() {
        return ResponseEntity.ok(service.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<User> user = service.getUserById(id);

        return user.isPresent()
                ? ResponseEntity.ok(user.get())
                : ResponseEntity.status(404).body("User not found");
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody User user) {
        return ResponseEntity.ok(service.updateUser(id, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.deleteUser(id);
        return ResponseEntity.ok("User deleted successfully");
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<List<User>> search(@PathVariable String name) {
        return ResponseEntity.ok(service.searchByName(name));
    }
}