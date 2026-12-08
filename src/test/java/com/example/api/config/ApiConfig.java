package com.example.api.config;

public final class ApiConfig {
    private static final String DEFAULT_BASE_URL = "https://reqres.in";
    private static final String DEFAULT_API_KEY = "reqres-free-v1";

    private ApiConfig() {
    }

    public static String baseUrl() {
        return System.getenv().getOrDefault("API_BASE_URL", DEFAULT_BASE_URL);
    }

    public static String apiKey() {
        return System.getenv().getOrDefault("REQRES_API_KEY", DEFAULT_API_KEY);
    }
}
