package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.User;

@Service
public class UserService {

    private final List<User> users = new ArrayList<>();

    public User addUser(User user) {
        if (users.isEmpty()) {
            user.setUserId(1L);
        } else {
            long nextId = users.get(users.size() - 1).getUserId() + 1;
            user.setUserId(nextId);
        }
        users.add(user);
        return user;
    }

    public List<User> getAllUsers() {
        return users;
    }

    public User getUserById(Long id) {
        return users.stream()
                .filter(u -> u.getUserId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public User updateUser(Long id, User updated) {
        User existing = getUserById(id);
        if (existing != null) {
            existing.setUsername(updated.getUsername());
            existing.setFullName(updated.getFullName());
            existing.setEmail(updated.getEmail());
            existing.setRole(updated.getRole());
            return existing;
        }
        updated.setUserId(id);
        users.add(updated);
        return updated;
    }

    public Page<User> getUsersPage(Pageable pageable) {
        int pageSize = pageable.getPageSize();
        int pageNumber = pageable.getPageNumber();
        int fromIndex = pageNumber * pageSize;
        int toIndex = Math.min(fromIndex + pageSize, users.size());

        List<User> pageContent = new ArrayList<>();
        if (fromIndex < users.size()) {
            pageContent = users.subList(fromIndex, toIndex);
        }

        return new PageImpl<>(pageContent, pageable, users.size());
    }

    // Day 12 helpers

    public List<User> getUsersByRole(String role) {
        return users.stream()
                .filter(u -> role.equals(u.getRole()))
                .collect(Collectors.toList());
    }

    public User getUserByEmail(String email) {
        return users.stream()
                .filter(u -> email.equals(u.getEmail()))
                .findFirst()
                .orElse(null);
    }
}
