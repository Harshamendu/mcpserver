package com.amcn.mcpserver.service;

import com.amcn.mcpserver.model.*;
import com.amcn.mcpserver.repository.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;


@Service
public class SkuService {
    private static final Logger logger = LoggerFactory.getLogger(SkuService.class);

    @Autowired
    private SkuRepository skuRepository;
    @Autowired
    private CurrencyRepository currencyRepository;
    @Autowired
    private PlatformRepository platformRepository;
    @Autowired
    private PlatformSkuServiceRepository serviceRepository;

    @Autowired
    private SkuTransactionalService skuTransactionalService;

    @Tool(
            name = "create_sku",
            description = "Creates a new SKU with the given name, price, description, currency, platform, service, trial period, frequency and status. If currency, platform, or service does not exist, it will be created."
    )
    public Sku createSku(
            @ToolParam(description = "Name of the SKU") String name,
            @ToolParam(description = "Price of the SKU") String price,
            @ToolParam(description = "Description of the SKU") String description,
            @ToolParam(description = "Trial days of the SKU") String trialPeriod,
            @ToolParam(description = "Frequency of the SKU") String frequency,
            @ToolParam(description = "Status of the SKU") String status,
            @ToolParam(description = "Currency name") String currencyName,
            @ToolParam(description = "Currency alpha3 code") String currencyAlpha3,
            @ToolParam(description = "Platform name") String platformName,
            @ToolParam(description = "Platform display name") String platformDisplayName,
            @ToolParam(description = "Service name") String serviceName,
            @ToolParam(description = "Service short name") String serviceShortName,
            @ToolParam(description = "Service display name") String serviceDisplayName,
            @ToolParam(description = "Service code") String serviceCode
    ) {
        // Currency
        Currency currency = currencyRepository.findByName(currencyName)
                .or(() -> currencyRepository.findByAlpha3(currencyAlpha3))
                .orElseGet(() -> {
                    Currency c = new Currency();
                    c.setName(currencyName);
                    c.setAlpha3(currencyAlpha3);
                    c.setNumeric(0); // Set as needed
                    logger.info("Creating new Currency: name={}, alpha3={}", currencyName, currencyAlpha3);
                    try {
                        return currencyRepository.save(c);
                    } catch (Exception e) {
                        logger.error("Error inserting Currency: {}", e.getMessage(), e);
                        throw new RuntimeException("Failed to insert Currency", e);
                    }
                });

        // Platform
        Platform platform = platformRepository.findByName(platformName)
                .orElseGet(() -> {
                    Platform p = new Platform();
                    p.setName(platformName);
                    p.setDisplayName(platformDisplayName);
                    logger.info("Creating new Platform: name={}, displayName={}", platformName, platformDisplayName);
                    try {
                        return platformRepository.save(p);
                    } catch (Exception e) {
                        logger.error("Error inserting Platform: {}", e.getMessage(), e);
                        throw new RuntimeException("Failed to insert Platform", e);
                    }
                });

        // Service
        PlatformSkuService service = serviceRepository.findByName(serviceName)
                .orElseGet(() -> {
                    PlatformSkuService s = new PlatformSkuService();
                    s.setName(serviceName);
                    s.setShortName(serviceShortName);
                    s.setDisplayName(serviceDisplayName);
                    s.setCode(serviceCode);
                    logger.info("Creating new Service: name={}, shortName={}, displayName={}, code={}", serviceName, serviceShortName, serviceDisplayName, serviceCode);
                    try {
                        return serviceRepository.save(s);
                    } catch (Exception e) {
                        logger.error("Error inserting Service: {}", e.getMessage(), e);
                        throw new RuntimeException("Failed to insert Service", e);
                    }
                });

       return skuRepository.findByName(name)
                .orElseGet(() -> {
                    Sku s;
                      try {
                          s = new Sku();
                          s.setName(name);
                          s.setPrice(new BigDecimal(price));
                          s.setDescription(description);
                          s.setCurrency(currency);
                          s.setPlatform(platform);
                          s.setPlatformSkuService(service);
                          s.setTrialPeriod(Short.valueOf(trialPeriod));
                          s.setStatus(status.toUpperCase());
                          s.setFrequency(frequency.toUpperCase());
                      } catch (Exception e) {
                          logger.error("Error creating SKU object: {}", e.getMessage(), e);
                          throw new RuntimeException("Failed to create SKU object", e);
                      }
                    logger.info("Creating SKU with name {}, price {}, description {}, currency {}, platform {}, service {}, trialPeriod {}",
                            name, price, description, currencyName, platformName, serviceName, trialPeriod);
                    try {
                        return skuRepository.save(s);
                    } catch (Exception e) {
                        logger.error("Error inserting SKU: {}", e.getMessage(), e);
                        throw new RuntimeException("Failed to insert SKU", e);
                    }
                });
    }

    @Tool(
            name = "get_sku_by_name",
            description = "Retrieves a SKU by its name."
    )
    public Sku getSkuByName(
            @ToolParam(description = "Name of the SKU") String name
    ) {
        logger.info("Getting SKU with name {}", name);
        return skuRepository.findByName(name)
                .orElseThrow(() -> new IllegalArgumentException("SKU not found with name " + name));
    }

    @Tool(
            name = "get_all_skus",
            description = "Retrieves all SKUs."
    )
    public List<Sku> getAllSkus() {
        logger.info("Getting all SKUs");
        return skuRepository.findAll();
    }

    @Tool(
            name = "update_sku_price_by_name",
            description = "Updates an existing SKU by name. Only non-null fields will be updated."
    )
    public Sku updateSkuPriceByName(
            @ToolParam(description = "New name of the SKU") String name,
            @ToolParam(description = "New price of the SKU") String price
    ) {
        Sku sku;
        try {
            sku = skuRepository.findByName(name)
                    .orElseThrow(() -> new IllegalArgumentException("SKU not found with name " + name));
            if (price != null) sku.setPrice(new BigDecimal(price));
            // Save or further processing here if needed
        } catch (Exception e) {
            logger.error("Error updating SKU: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to update SKU", e);
        }
        logger.info("Updating SKU with name={}, price={}", name, price);
        try {
            return skuRepository.save(sku);
        } catch (Exception e) {
            logger.error("Error updating SKU: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to update SKU", e);
        }
    }

    @Tool(
            name = "delete_sku_by_name",
            description = "Deletes a SKU by its name."
    )
    public boolean deleteSkuByName(
            @ToolParam(description = "Name of the SKU") String name
    ) {
        return skuTransactionalService.deleteSkuByName(name);
    }


}