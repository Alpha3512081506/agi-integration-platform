package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.security.AppUser;
import com.agi.agi_integration_platform.security.Role;
import com.agi.agi_integration_platform.security.RoleRepository;
import com.agi.agi_integration_platform.security.UserRepository;
import com.agi.agi_integration_platform.service.AppUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AppUserServiceImpl implements AppUserService {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public List<AppUser> listerTous() {
        return userRepository.findAll();
    }



    @Override
    public Optional<AppUser> trouverParUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public AppUser enregistrer(AppUser user) {
        return userRepository.save(user);
    }

    @Override
    public void supprimer(Long id) {
        userRepository.deleteById(id);
    }
    @Override
    public AppUser trouverParId(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Utilisateur introuvable avec l'ID : " + id));
    }


@Override
public List<AppUser> findAllUsers() {
        return userRepository.findAll();
    }

    @Override
    public Optional<AppUser> findUserById(Long id) {
        return userRepository.findById(id);
    }
@Override
public List<Role> findAllRoles() {
        return roleRepository.findAll();
    }

@Override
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
