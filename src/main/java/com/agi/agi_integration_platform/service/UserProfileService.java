
    package com.agi.agi_integration_platform.service;

import com.agi.agi_integration_platform.entities.UserProfile;
import com.agi.agi_integration_platform.security.AppUser;

import java.util.List;
import java.util.Optional;

    public interface UserProfileService {
        UserProfile save(UserProfile profile);
        Optional<UserProfile> findById(Long id);
        Optional<UserProfile> findByUserId(Long userId);
        List<UserProfile> findAll();
        void delete(Long id);
        UserProfile trouverParUser(Long id);

}
