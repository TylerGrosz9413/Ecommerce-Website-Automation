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

    public Response putToAllBrands(Map<String, ?> requestBody) {
        return apiClient.putJson("/brandsList", requestBody);
    }

}
