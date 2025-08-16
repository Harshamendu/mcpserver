package com.amcn.mcpserver.service;

import com.amcn.mcpserver.repository.SkuRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class SkuTransactionalService {
    private static final Logger logger = LoggerFactory.getLogger(SkuTransactionalService.class);

    private final SkuRepository skuRepository;

    public SkuTransactionalService(SkuRepository skuRepository) {
        this.skuRepository = skuRepository;
    }

    @Transactional
    public boolean deleteSkuByName(String name) {
        logger.info("Deleting SKU with name {}", name);
        try {
            skuRepository.deleteByName(name);
        } catch (Exception e) {
            logger.error("Error deleting SKU: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to delete SKU", e);
        }
        return true;
    }
}