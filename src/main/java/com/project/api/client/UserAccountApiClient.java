package com.project.api.client;

import java.util.Map;

import io.restassured.response.Response;

public class UserAccountApiClient {
    

    private final ApiClient apiClient;

    public UserAccountApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public UserAccountApiClient() {
        this(new ApiClient());
    }

    public Response getUserAccountDetailByEmail(String email) {
        return apiClient.get("/getUserDetailByEmail", Map.of("email", email));
    }

    public Response postToCreateUser(Map<String, ?> formParameters) {
        return apiClient.post("/createAccount", formParameters);
    }

    public Response putToUpdateUser(Map<String, ?> formParameters) {
        return apiClient.put("/updateAccount", formParameters);
    }

    public Response deleteToDeleteUser(Map<String, ?> formParameters) {
        return apiClient.delete("/deleteAccount", formParameters);
    }

}
