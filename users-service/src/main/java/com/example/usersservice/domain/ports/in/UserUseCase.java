package com.example.usersservice.domain.ports.in;

import com.example.usersservice.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserUseCase {
    User createUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    User updateUser(Long id, User user);
    void deleteUser(Long id);
}
