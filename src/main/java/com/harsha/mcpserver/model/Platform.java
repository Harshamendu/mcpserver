package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "platform")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Platform {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Short id;

    @Column(name = "name", unique = true, nullable = false, length = 128)
    private String name;

    @Column(name = "display_name", unique = true, nullable = false, length = 128)
    private String displayName;
}