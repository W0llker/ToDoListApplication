package org.example.service;

import org.example.entity.User;
import org.example.entity.UserRole;
import org.example.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class UserService {

    private final UserRepository repository;

    @Autowired
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public void save(User user) {
        repository.save(user);
    }

    public void delete(int id) {
        repository.deleteById(id);
    }

    public void updateRole(int id, UserRole role) {
        repository.updateUserRole(id, role);
    }

    public Optional<User> findById(int id) {
        return repository.findById(id);
    }

    public List<User> findAllByRoleIn(Iterable<UserRole> roles) {
        return repository.findAllByRoleInOrderById(roles);
    }

    public User getCurrentUser() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        return repository
                .findByEmailIgnoreCase(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));
    }
}
