package com.agi.agi_integration_platform.repository;

import com.agi.agi_integration_platform.entities.Image;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ImageRepository extends JpaRepository<Image, Long> {
}
