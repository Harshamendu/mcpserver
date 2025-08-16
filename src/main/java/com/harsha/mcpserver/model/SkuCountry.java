package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "sku_country")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkuCountry {
    @EmbeddedId
    private SkuCountryId id;

    @MapsId("skuId")
    @ManyToOne
    @JoinColumn(name = "sku_id")
    private Sku sku;

    @MapsId("countryId")
    @ManyToOne
    @JoinColumn(name = "country_id")
    private Country country;
}