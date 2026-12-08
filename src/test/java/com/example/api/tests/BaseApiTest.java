package com.example.api.tests;

import com.example.api.config.ApiConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.http.ContentType.JSON;

public abstract class BaseApiTest {
    protected RequestSpecification requestSpecification;

    @BeforeClass
    public void setUpRequestSpecification() {
        requestSpecification = new RequestSpecBuilder()
                .setBaseUri(ApiConfig.baseUrl())
                .setContentType(JSON)
                .addHeader("x-api-key", ApiConfig.apiKey())
                .build();
    }
}
