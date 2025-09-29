package com.example.usersservice.domain.ports.out;

import com.example.usersservice.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);
    List<User> findAll();
    Optional<User> findById(Long id);
    void deleteById(Long id);
    Optional<User> updateUser(Long id, User user);
}
