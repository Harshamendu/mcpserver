package com.amcn.mcpserver.repository;

import com.amcn.mcpserver.model.PlatformSkuService;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PlatformSkuServiceRepository extends JpaRepository<PlatformSkuService, Short> {
    Optional<PlatformSkuService> findByName(String serviceName);
}
