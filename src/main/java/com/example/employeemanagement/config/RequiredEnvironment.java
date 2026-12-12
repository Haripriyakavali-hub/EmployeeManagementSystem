package com.example.employeemanagement.config;

public final class RequiredEnvironment {

    private RequiredEnvironment() {
    }

    public static String get(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Set the required environment variable " + name + " before startup.");
        }
        return value;
    }
}
