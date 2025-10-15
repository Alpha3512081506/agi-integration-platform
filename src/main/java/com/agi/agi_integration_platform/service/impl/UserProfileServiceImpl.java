package com.agi.agi_integration_platform.service.impl;

import com.agi.agi_integration_platform.entities.UserProfile;
import com.agi.agi_integration_platform.repository.UserProfileRepository;
import com.agi.agi_integration_platform.security.AppUser;
import com.agi.agi_integration_platform.service.UserProfileService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserProfileServiceImpl implements UserProfileService {

    private final UserProfileRepository userProfileRepository;

    @Override
    public UserProfile save(UserProfile profile) {
        return userProfileRepository.save(profile);
    }

    @Override
    public Optional<UserProfile> findById(Long id) {
        return userProfileRepository.findById(id);
    }

    @Override
    public Optional<UserProfile> findByUserId(Long userId) {
        return userProfileRepository.findByUserId(userId);
    }

    @Override
    public List<UserProfile> findAll() {
        return userProfileRepository.findAll();
    }

    @Override
    public void delete(Long id) {
        userProfileRepository.deleteById(id);
    }

    @Override
    public UserProfile trouverParUser(Long id) {
        Optional<UserProfile> byUserId = userProfileRepository.findByUserId(id);
        if(byUserId.isPresent()){
            return byUserId.get();
        }
        return null;
    }

}
