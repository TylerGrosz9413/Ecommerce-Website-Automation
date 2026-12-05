package com.project.api.client;

import java.util.Map;

import io.restassured.response.Response;

public class LoginApiClient {
    

    private final ApiClient apiClient;

    public LoginApiClient(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public LoginApiClient() {
        this(new ApiClient());
    }

    public Response postToVerifyLogin(Map<String, ?> formParameters) {
        return apiClient.post("/verifyLogin", formParameters);
    }

    // public Response postToVerifyLoginJson(Object body) {
    //     return apiClient.postJson("/verifyLogin", body);
    // }

    public Response deleteToVerifyLogin() {
        return apiClient.delete("/verifyLogin");
    }

    public Response deleteToVerifyLoginWithFormParams(Map<String, ?> formParameters) {
        return apiClient.delete("/verifyLogin", formParameters);
    }

}
