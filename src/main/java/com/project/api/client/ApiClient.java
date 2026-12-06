package com.project.api.client;

import java.util.Map;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class ApiClient {
    
    private final String baseUri;
    private final String basePath;

    public ApiClient() {
        this("https://automationexercise.com", "/api");
    }

    public ApiClient(String baseUri, String basePath) {
        this.baseUri = baseUri;
       this.basePath = basePath; 
    }

    private RequestSpecification createRequest() {
        RestAssured.baseURI = baseUri;
        RestAssured.basePath = basePath;

        return RestAssured.given()
                .header("Accept", "application/json")
                .header("Content-Type", "application/x-www-form-urlencoded");
    }

    public Response get(String path) {
        return createRequest()
                .when()
                .get(path);
    }

    public Response get(String path, Map<String, ?> queryParameters) {
        return createRequest()
                .queryParams(queryParameters)
                .when()
                .get(path);
    }

    public Response getWithPathParam(String path, String pathParameter) {
        return createRequest()
                .pathParam("param", pathParameter)
                .when()
                .get(path);
    }

    public Response getWithPathParams(String path, Map<String, ?> pathParameters) {
        return createRequest()
                .pathParams(pathParameters)
                .when()
                .get(path);
    }

    public Response post(String path, Map<String, ?> formParameters) {
        return createRequest()
                .formParams(formParameters)
                .when()
                .post(path);
    }

    public Response postWithoutFormParams(String path) {
        return createRequest()
                .when()
                .post(path);
    }

    public Response postJson(String path, Object body) {
        return RestAssured.given()
                .baseUri(baseUri)
                .basePath(basePath)
                .header("Accept", "application/json")
                .contentType("application/json")
                .body(body)
                .when()
                .post(path);
    }

    public Response put(String path, Map<String, ?> formParameters) {
        return createRequest()
                .formParams(formParameters)
                .when()
                .put(path);
    }

    public Response putJson(String path, Object body) {
        return RestAssured.given()
                .baseUri(baseUri)
                .basePath(basePath)
                .header("Accept", "application/json")
                .contentType("application/json")
                .body(body)
                .when()
                .put(path);
    }

    public Response delete(String path) {
        return createRequest()
                .when()
                .delete(path);
    }

    public Response delete(String path, Map<String, ?> formParameters) {
    return createRequest()
            .formParams(formParameters)
            .when()
            .delete(path);
}
    
}
