package com.amcn.mcpserver.service;

import com.amcn.mcpserver.model.Currency;
import com.amcn.mcpserver.repository.CurrencyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyService {
    private static final Logger logger = LoggerFactory.getLogger(CurrencyService.class);

    @Autowired
    private CurrencyRepository currencyRepository;

    @Tool(name = "create_currency", description = "Creates a new currency with the given name and alpha3 code.")
    public Currency createCurrency(
            @ToolParam(description = "Name of the currency") String name,
            @ToolParam(description = "Alpha3 code of the currency") String alpha3,
            @ToolParam(description = "Numeric code of the currency") Integer numeric
    ) {
        Currency currency = new Currency();
        currency.setName(name);
        currency.setAlpha3(alpha3);
        currency.setNumeric(numeric);
        logger.info("Creating currency: name={}, alpha3={}, numeric={}", name, alpha3, numeric);
        return currencyRepository.save(currency);
    }

    @Tool(name = "get_currency_by_id", description = "Retrieves a currency by its ID.")
    public Currency getCurrencyById(@ToolParam(description = "ID of the currency") Short id) {
        logger.info("Getting currency with id {}", id);
        return currencyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Currency not found with id " + id));
    }

    @Tool(name = "get_all_currencies", description = "Retrieves all currencies.")
    public List<Currency> getAllCurrencies() {
        logger.info("Getting all currencies");
        return currencyRepository.findAll();
    }

    @Tool(name = "update_currency", description = "Updates a currency by ID.")
    public Currency updateCurrency(
            @ToolParam(description = "ID of the currency") Short id,
            @ToolParam(description = "New name of the currency") String name,
            @ToolParam(description = "New alpha3 code") String alpha3,
            @ToolParam(description = "New numeric code") Integer numeric
    ) {
        Currency currency = currencyRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Currency not found with id " + id));
        if (name != null) currency.setName(name);
        if (alpha3 != null) currency.setAlpha3(alpha3);
        if (numeric != null) currency.setNumeric(numeric);
        logger.info("Updating currency id {}: name={}, alpha3={}, numeric={}", id, name, alpha3, numeric);
        return currencyRepository.save(currency);
    }

    @Tool(name = "delete_currency", description = "Deletes a currency by its ID.")
    public boolean deleteCurrency(@ToolParam(description = "ID of the currency") Short id) {
        logger.info("Deleting currency with id {}", id);
        currencyRepository.deleteById(id);
        return true;
    }
}