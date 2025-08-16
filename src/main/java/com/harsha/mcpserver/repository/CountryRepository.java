package com.amcn.mcpserver.repository;

import com.amcn.mcpserver.model.Country;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CountryRepository extends JpaRepository<Country, Short> {

}
