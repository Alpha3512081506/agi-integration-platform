package com.agi.agi_integration_platform.security;


import com.agi.agi_integration_platform.security.Role;
import com.agi.agi_integration_platform.security.RoleRepository;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class RoleInitializer {

    private final RoleRepository roleRepository;

    @PostConstruct
    public void initRoles() {
        if (roleRepository.findByName("ROLE_ADMIN") == null) {
            roleRepository.save(new Role(null, "ROLE_ADMIN", null));
        }
        if (roleRepository.findByName("ROLE_USER") == null) {
            roleRepository.save(new Role(null, "ROLE_USER", null));
        }
    }
}
