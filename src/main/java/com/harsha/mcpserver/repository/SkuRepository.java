package com.amcn.mcpserver.repository;

import com.amcn.mcpserver.model.Sku;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SkuRepository extends JpaRepository<Sku, Integer> {

    Optional<Sku> findByName(String name);

    void deleteByName(String name);
}
