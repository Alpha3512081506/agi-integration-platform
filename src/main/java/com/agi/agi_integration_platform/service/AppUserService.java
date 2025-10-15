package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.security.AppUser;
import com.agi.agi_integration_platform.security.Role;

import java.util.List;
import java.util.Optional;

public interface AppUserService {

    List<AppUser> listerTous();

    AppUser trouverParId(Long id);

    Optional<AppUser> trouverParUsername(String username);

    AppUser enregistrer(AppUser user);

    void supprimer(Long id);

    List<AppUser> findAllUsers();

    Optional<AppUser> findUserById(Long id);

    List<Role> findAllRoles();

    AppUser saveUser(AppUser user, String rawPassword, List<Long> roleIds);
}
