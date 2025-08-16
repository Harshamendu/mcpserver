package com.amcn.mcpserver.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = true)
public class PlanFrequencyEnumConverter implements AttributeConverter<PlanFrequencyEnum, String> {
    @Override
    public String convertToDatabaseColumn(PlanFrequencyEnum attribute) {
        return attribute == null ? null : attribute.name();
    }

    @Override
    public PlanFrequencyEnum convertToEntityAttribute(String dbData) {
        return dbData == null ? null : PlanFrequencyEnum.valueOf(dbData);
    }
}
