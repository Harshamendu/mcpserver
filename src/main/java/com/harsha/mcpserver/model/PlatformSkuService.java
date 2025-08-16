package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "service")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlatformSkuService {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    @Column(name = "name", unique = true, nullable = false, length = 128)
    private String name;

    @Column(name = "short_name", unique = true, nullable = false, length = 8)
    private String shortName;

    @Column(name = "display_name", unique = true, nullable = false, length = 256)
    private String displayName;

    @Column(name = "code", unique = true, nullable = false, length = 16)
    private String code;
}