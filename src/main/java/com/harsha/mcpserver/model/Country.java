package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "country")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Country {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    @Column(name = "name", unique = true, nullable = false, length = 1024)
    private String name;

    @Column(name = "official_name")
    private String officialName;

    @Column(name = "alpha_2", unique = true, nullable = false, length = 2)
    private String alpha2;

    @Column(name = "alpha_3", unique = true, nullable = false, length = 3)
    private String alpha3;

    @Column(name = "numeric", unique = true, nullable = false)
    private Integer numeric;

    @Column(name = "region", length = 2)
    private String region;
}
