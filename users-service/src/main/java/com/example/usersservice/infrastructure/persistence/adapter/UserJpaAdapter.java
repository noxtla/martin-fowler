package com.example.usersservice.infrastructure.persistence.adapter;

import com.example.usersservice.domain.model.User;
import com.example.usersservice.domain.ports.out.UserRepositoryPort;
import com.example.usersservice.infrastructure.persistence.entity.UserEntity;
import com.example.usersservice.infrastructure.persistence.repository.UserJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class UserJpaAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;

    public UserJpaAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity userEntity = new UserEntity(null, user.getName(), user.getEmail());
        UserEntity savedEntity = userJpaRepository.save(userEntity);
        return new User(savedEntity.getId(), savedEntity.getName(), savedEntity.getEmail());
    }

    @Override
    public List<User> findAll() {
        return userJpaRepository.findAll().stream()
                .map(entity -> new User(entity.getId(), entity.getName(), entity.getEmail()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<User> findById(Long id) {
        return userJpaRepository.findById(id)
                .map(entity -> new User(entity.getId(), entity.getName(), entity.getEmail()));
    }

    @Override
    public void deleteById(Long id) {
        userJpaRepository.deleteById(id);
    }

    @Override
    public Optional<User> updateUser(Long id, User user) {
        return userJpaRepository.findById(id)
                .map(entity -> {
                    entity.setName(user.getName());
                    entity.setEmail(user.getEmail());
                    UserEntity updatedEntity = userJpaRepository.save(entity);
                    return new User(updatedEntity.getId(), updatedEntity.getName(), updatedEntity.getEmail());
                });
    }
}
