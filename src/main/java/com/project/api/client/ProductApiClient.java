package com.project.api.client;

import java.util.Map;

import io.restassured.response.Response;

public class ProductApiClient {
    

    private final ApiClient apiClient;

    public ProductApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }
    
    public ProductApiClient() {
        this(new ApiClient());
    }

    public Response getAllProducts() {
        return apiClient.get("/productsList");
    }

    public Response postToAllProducts(Map<String, Object> jsonBody) {
        // Map<String, Object> body = Map.of(
        // "name", "Blue T-Shirt",
        // "price", 25,
        // "brand", "Example Brand", 
        // "category", "Women - Dress");
        return apiClient.postJson("/productsList", jsonBody);
    }

    public Response searchProducts(String searchTerm) {
        return apiClient.post(
                "/searchProduct",
                Map.of("search_product", searchTerm)
        );
    }

    public Response searchProductsWithoutSearchTerm() {
        return apiClient.postWithoutFormParams("/searchProduct");
    }

}
