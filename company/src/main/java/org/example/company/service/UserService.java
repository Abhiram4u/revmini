package org.example.company.service;
import org.example.company.enums.UserStatus;
import org.example.company.model.Role;
import org.example.company.model.User;
import org.example.company.repository.RoleRepository;
import org.example.company.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private UserRepository userRepository;
    private RoleRepository roleRepository;

    @Autowired
    public UserService(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    public User createUser(User user) {
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        Role role = roleRepository
                .findByRoleName(user.getRole().getRoleName())
                .orElseThrow(() -> new RuntimeException("Role not found"));



        user.setRole(role);
        user.setStatus(UserStatus.ACTIVE);

        return userRepository.save(user);
    }}

