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

    public Response getUserAccountDetailByEmail(Map<String, ?> email) {
        return apiClient.getWithPathParams("/getUserDetailByEmail", email);
    }

    public Response postToCreateUser(Object body) {
        return apiClient.postJson("/createAccount", body);
    }

    public Response putToUpdateUser(Object body) {
        return apiClient.putJson("/updateAccount", body);
    }

    public Response deleteToDeleteUser(Map<String, ?> formParameters) {
        return apiClient.delete("/deleteAccount", formParameters);
    }

}
