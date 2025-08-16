package com.amcn.mcpserver.service;

import com.amcn.mcpserver.model.Country;
import com.amcn.mcpserver.repository.CountryRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CountryService {
    private static final Logger logger = LoggerFactory.getLogger(CountryService.class);

    @Autowired
    private CountryRepository countryRepository;

    @Tool(name = "create_country", description = "Creates a new country with the given name and codes.")
    public Country createCountry(
            @ToolParam(description = "Name of the country") String name,
            @ToolParam(description = "Official name of the country") String officialName,
            @ToolParam(description = "Alpha2 code") String alpha2,
            @ToolParam(description = "Alpha3 code") String alpha3,
            @ToolParam(description = "Numeric code") Integer numeric,
            @ToolParam(description = "Region") String region
    ) {
        Country country = new Country();
        country.setName(name);
        country.setOfficialName(officialName);
        country.setAlpha2(alpha2);
        country.setAlpha3(alpha3);
        country.setNumeric(numeric);
        country.setRegion(region);
        logger.info("Creating country: name={}, alpha2={}, alpha3={}, numeric={}", name, alpha2, alpha3, numeric);
        return countryRepository.save(country);
    }

    @Tool(name = "get_country_by_id", description = "Retrieves a country by its ID.")
    public Country getCountryById(@ToolParam(description = "ID of the country") Short id) {
        logger.info("Getting country with id {}", id);
        return countryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Country not found with id " + id));
    }

    @Tool(name = "get_all_countries", description = "Retrieves all countries.")
    public List<Country> getAllCountries() {
        logger.info("Getting all countries");
        return countryRepository.findAll();
    }

    @Tool(name = "update_country", description = "Updates a country by ID.")
    public Country updateCountry(
            @ToolParam(description = "ID of the country") Short id,
            @ToolParam(description = "New name") String name,
            @ToolParam(description = "New official name") String officialName,
            @ToolParam(description = "New alpha2 code") String alpha2,
            @ToolParam(description = "New alpha3 code") String alpha3,
            @ToolParam(description = "New numeric code") Integer numeric,
            @ToolParam(description = "New region") String region
    ) {
        Country country = countryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Country not found with id " + id));
        if (name != null) country.setName(name);
        if (officialName != null) country.setOfficialName(officialName);
        if (alpha2 != null) country.setAlpha2(alpha2);
        if (alpha3 != null) country.setAlpha3(alpha3);
        if (numeric != null) country.setNumeric(numeric);
        if (region != null) country.setRegion(region);
        logger.info("Updating country id {}: name={}, alpha2={}, alpha3={}, numeric={}", id, name, alpha2, alpha3, numeric);
        return countryRepository.save(country);
    }

    @Tool(name = "delete_country", description = "Deletes a country by its ID.")
    public boolean deleteCountry(@ToolParam(description = "ID of the country") Short id) {
        logger.info("Deleting country with id {}", id);
        countryRepository.deleteById(id);
        return true;
    }
}