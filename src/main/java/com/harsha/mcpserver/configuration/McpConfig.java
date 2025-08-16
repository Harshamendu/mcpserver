package com.amcn.mcpserver.configuration;

import com.amcn.mcpserver.service.*;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class McpConfig {


    @Bean
    public ToolCallbackProvider createToolCallbackProvider(
            SkuService skuService, PlatformService platformService,
            CurrencyService currencyService, CountryService countryService) {
        return MethodToolCallbackProvider.builder()
                .toolObjects(skuService,
                        platformService,
                        currencyService,
                        countryService)
                .build();
    }

}