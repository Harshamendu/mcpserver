package com.amcn.mcpserver.repository;

import com.amcn.mcpserver.model.Platform;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlatformRepository extends JpaRepository<Platform, Short>{

    Optional<Platform> findByName(String platformName);
}
