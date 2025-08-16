package com.amcn.mcpserver.repository;

import com.amcn.mcpserver.model.SkuCurrency;
import com.amcn.mcpserver.model.SkuCurrencyId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SkuCurrencyRepository  extends JpaRepository<SkuCurrency, SkuCurrencyId>{
}
