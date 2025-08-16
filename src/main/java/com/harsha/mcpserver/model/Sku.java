package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "sku")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Sku {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "name", unique = true, nullable = false, length = 128)
    private String name;

    @Column(name = "long_name", length = 256)
    private String longName;

    @Column(name = "legacy_cisco_name", length = 128)
    private String legacyCiscoName;

    @Column(name = "legacy_stripe_name", length = 128)
    private String legacyStripeName;

    @Column(name = "price", nullable = false, precision = 15, scale = 6)
    private BigDecimal price;

    @Column(name = "trial_period", nullable = false)
    private Short trialPeriod;

    @Column(name = "description")
    private String description;

    @ManyToOne(cascade = {})
    @JoinColumn(name = "currency_id", nullable = false)
    private Currency currency;


    @Column(name = "frequency")
    private String frequency;

    @ManyToOne(cascade = {})
    @JoinColumn(name = "platform_id", nullable = false)
    private Platform platform;

    @ManyToOne(cascade = {})
    @JoinColumn(name = "service_id", nullable = false)
    private PlatformSkuService platformSkuService;

    @Column(name = "status")
    private String status;

    @Column(name = "is_qc")
    private Boolean isQc;

    @Column(name = "store_api_version")
    private Short storeApiVersion;

    @Column(name = "tier", length = 64)
    private String tier;
}