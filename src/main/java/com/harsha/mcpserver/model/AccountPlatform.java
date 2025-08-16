package com.amcn.mcpserver.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "account_platform")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AccountPlatform {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "platform_id", nullable = false)
    private Platform platform;

    @Column(name = "user_id", nullable = false)
    private Integer userId;

    @Column(name = "source_platform_id", length = 256)
    private String sourcePlatformId;
}
