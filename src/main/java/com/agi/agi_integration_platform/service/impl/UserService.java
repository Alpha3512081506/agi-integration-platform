package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.security.AppUser;
import com.agi.agi_integration_platform.security.Role;
import com.agi.agi_integration_platform.security.RoleRepository;
import com.agi.agi_integration_platform.security.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<AppUser> findAllUsers() {
        return userRepository.findAll();
    }

    public Optional<AppUser> findUserById(Long id) {
        return userRepository.findById(id);
    }

    public List<Role> findAllRoles() {
        return roleRepository.findAll();
    }

    public AppUser saveUser(AppUser user, String rawPassword, List<Long> roleIds) {
        if (rawPassword != null && !rawPassword.isEmpty()) {
            user.setPassword(passwordEncoder.encode(rawPassword));
        }
        // Récupérer les rôles par leurs IDs
        Set<Role> roles = roleIds.stream()
                .map(roleId -> roleRepository.findById(roleId).orElseThrow(() -> new RuntimeException("Role non trouvé")))
                .collect(Collectors.toSet());
        user.setRoles(roles);
        return userRepository.save(user);
    }
}
