package com.amcn.mcpserver.service;

import com.amcn.mcpserver.model.Platform;
import com.amcn.mcpserver.repository.PlatformRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlatformService {
    private static final Logger logger = LoggerFactory.getLogger(PlatformService.class);

    @Autowired
    private PlatformRepository platformRepository;

    @Tool(name = "create_platform", description = "Creates a new platform with the given name and display name.")
    public Platform createPlatform(
            @ToolParam(description = "Name of the platform") String name,
            @ToolParam(description = "Display name of the platform") String displayName
    ) {
        Platform platform = new Platform();
        platform.setName(name);
        platform.setDisplayName(displayName);
        logger.info("Creating platform: name={}, displayName={}", name, displayName);
        return platformRepository.save(platform);
    }

    @Tool(name = "get_platform_by_id", description = "Retrieves a platform by its ID.")
    public Platform getPlatformById(@ToolParam(description = "ID of the platform") Short id) {
        logger.info("Getting platform with id {}", id);
        return platformRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Platform not found with id " + id));
    }

    @Tool(name = "get_all_platforms", description = "Retrieves all platforms.")
    public List<Platform> getAllPlatforms() {
        logger.info("Getting all platforms");
        return platformRepository.findAll();
    }

    @Tool(name = "update_platform", description = "Updates a platform by ID.")
    public Platform updatePlatform(
            @ToolParam(description = "ID of the platform") Short id,
            @ToolParam(description = "New name of the platform") String name,
            @ToolParam(description = "New display name of the platform") String displayName
    ) {
        Platform platform = platformRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Platform not found with id " + id));
        if (name != null) platform.setName(name);
        if (displayName != null) platform.setDisplayName(displayName);
        logger.info("Updating platform id {}: name={}, displayName={}", id, name, displayName);
        return platformRepository.save(platform);
    }

    @Tool(name = "delete_platform", description = "Deletes a platform by its ID.")
    public boolean deletePlatform(@ToolParam(description = "ID of the platform") Short id) {
        logger.info("Deleting platform with id {}", id);
        platformRepository.deleteById(id);
        return true;
    }
}