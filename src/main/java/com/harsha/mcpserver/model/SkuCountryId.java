package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

import java.io.Serializable;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SkuCountryId implements Serializable {
    private Short skuId;
    private Short countryId;
}
