package com.amcn.mcpserver.repository;

import com.amcn.mcpserver.model.SkuCountry;
import com.amcn.mcpserver.model.SkuCountryId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkuCountryRepository  extends JpaRepository<SkuCountry, SkuCountryId> {
}
