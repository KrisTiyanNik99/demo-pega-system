package com.example.demopegasystem.models;

public enum PegaFieldType {
    STRING("String"),
    DOUBLE("Double"),
    INTEGER("Integer"),
    BOOLEAN("Boolean");

    private final String javaType;
    PegaFieldType(String javaType) {
        this.javaType = javaType;
    }

    public String getJavaType() {
        return javaType;
    }
}
