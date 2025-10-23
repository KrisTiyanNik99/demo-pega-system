package com.example.demopegasystem.models;

public class PegaFieldDefinition {
    private final String fieldName;
    private final PegaFieldType fieldType;

    public PegaFieldDefinition(String fieldName, PegaFieldType fieldType) {
        this.fieldName = fieldName;
        this.fieldType = fieldType;
    }

    public String getFieldName() {
        return fieldName;
    }

    public PegaFieldType getFieldType() {
        return fieldType;
    }
}
