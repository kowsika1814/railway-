package com.examly.springapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.User;
import com.examly.springapp.service.UserService;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<User> addUser(@RequestBody User user) {
        User saved = userService.addUser(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) {
        User user = userService.getUserById(id);
        if (user == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id,
                                           @RequestBody User user) {
        User updated = userService.updateUser(id, user);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/page/{pageNumber}/{pageSize}")
    public ResponseEntity<Page<User>> getUsersPage(@PathVariable int pageNumber,
                                                   @PathVariable int pageSize) {
        Pageable pageable = PageRequest.of(pageNumber, pageSize, Sort.by("username").ascending());
        Page<User> page = userService.getUsersPage(pageable);
        return ResponseEntity.ok(page);
    }

   // Day12_testGetUsersByRole and _NotFound
@GetMapping("/role/{role}")
public ResponseEntity<?> getUsersByRole(@PathVariable String role) {
List<User> usersByRole = userService.getUsersByRole(role);
if (usersByRole.isEmpty()) {
// 404 with exact message for role Admin
return ResponseEntity.status(HttpStatus.NOT_FOUND)
.body("No users found with role: " + role);
}
return ResponseEntity.ok(usersByRole);
}

// Day12_testGetUserByEmail and _NotFound
@GetMapping("/email/{email}")
public ResponseEntity<?> getUserByEmail(@PathVariable String email) {
User user = userService.getUserByEmail(email);
if (user == null) {
// 404 with exact message for notfound@example.com
return ResponseEntity.status(HttpStatus.NOT_FOUND)
.body("User not found with email: " + email);
}
return ResponseEntity.ok(user);
}
}