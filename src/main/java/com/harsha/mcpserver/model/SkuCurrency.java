package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "sku_currency")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkuCurrency {
    @EmbeddedId
    private SkuCurrencyId id;

    @Column(name = "price", precision = 15, scale = 6)
    private BigDecimal price;

    @MapsId("skuId")
    @ManyToOne
    @JoinColumn(name = "sku_id")
    private Sku sku;

    @MapsId("currencyId")
    @ManyToOne
    @JoinColumn(name = "currency_id")
    private Currency currency;
}