package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkuCurrencyId implements Serializable {
    private Integer skuId;
    private Short currencyId;
}
