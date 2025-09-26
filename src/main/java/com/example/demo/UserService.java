package com.example.demo;

import java.util.*;
import java.time.LocalDateTime;

public class UserService {
    private Map<Long, User> userDatabase = new HashMap<>();
    private Long nextId = 1L;

    public User createUser(String firstName, String lastName, String email) {
        if (email == null || !email.contains("@")) {
            throw new IllegalArgumentException("Invalid email address");
        }

        User user = new User();
        user.setId(nextId++);
        user.setFirstName(firstName);
        user.setLastName(lastName);
        user.setEmail(email);
        user.setCreatedAt(LocalDateTime.now());
        user.setActive(true);

        userDatabase.put(user.getId(), user);
        return user;
    }

    public User getUserById(Long id) {
        User user = userDatabase.get(id);
        if (user == null) {
            throw new NoSuchElementException("User not found with id: " + id);
        }
        return user;
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(userDatabase.values());
    }

    public User updateUser(Long id, String firstName, String lastName, String email) {
        User user = getUserById(id);

        if (firstName != null) {
            user.setFirstName(firstName);
        }
        if (lastName != null) {
            user.setLastName(lastName);
        }
        if (email != null && email.contains("@")) {
            user.setEmail(email);
        }

        user.setUpdatedAt(LocalDateTime.now());
        return user;
    }

    public boolean deleteUser(Long id) {
        return userDatabase.remove(id) != null;
    }

    public List<User> findUsersByLastName(String lastName) {
        List<User> result = new ArrayList<>();
        for (User user : userDatabase.values()) {
            if (user.getLastName().equalsIgnoreCase(lastName)) {
                result.add(user);
            }
        }
        return result;
    }

    public void deactivateUser(Long id) {
        User user = getUserById(id);
        user.setActive(false);
        user.setUpdatedAt(LocalDateTime.now());
    }

    public int getTotalActiveUsers() {
        int count = 0;
        for (User user : userDatabase.values()) {
            if (user.isActive()) {
                count++;
            }
        }
        return count;
    }
}
