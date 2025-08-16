package com.amcn.mcpserver.repository;

import com.amcn.mcpserver.model.Currency;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CurrencyRepository  extends JpaRepository<Currency, Short>  {

    Optional<Currency> findByName(String currencyName);

    Optional<Currency> findByAlpha3(String currencyAlpha3);
}
