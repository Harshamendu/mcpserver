package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "currency")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Currency {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    @Column(name = "name", unique = true, nullable = false, length = 1024)
    private String name;

    @Column(name = "alpha_3", unique = true, nullable = false, length = 3)
    private String alpha3;

    @Column(name = "numeric", unique = true, nullable = false)
    private Integer numeric;
}