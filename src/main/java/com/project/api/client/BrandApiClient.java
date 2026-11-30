package com.project.api.client;

import java.util.Map;

import io.restassured.response.Response;

public class BrandApiClient {
    
    private final ApiClient apiClient;

    public BrandApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public BrandApiClient() {
        this(new ApiClient());
    }

    public Response getAllBrands() {
        return apiClient.get("/brandsList");
    }

    public Response putToAllBrands() {
        Map<String, Object> body = Map.of(
        "name", "Blue T-Shirt",
        "price", 25,
        "brand", "Example Brand", 
        "category", "Women - Dress");
        return apiClient.putJson("/brandsList", body);
    }

}
