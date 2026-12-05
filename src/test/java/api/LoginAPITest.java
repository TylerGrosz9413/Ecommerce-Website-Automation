package api;

import java.util.Map;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.api.client.LoginApiClient;

import base.BaseTest;
import io.restassured.response.Response;

public class LoginAPITest extends BaseTest {
    
    @Test 
    public void postToLoginWithValidCredentials() {
        SoftAssert softAssert = new SoftAssert();
        LoginApiClient loginApiClient = new LoginApiClient();
        Response response = loginApiClient.postToVerifyLogin(Map.of(
            "email", "tt@hotmail.com",
            "password", "pressone"
        ));
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 200, 
        "Validating the response code after logging in with valid credentials.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "User exists!", 
        "Validating the success message after logging in with valid credentials.");
        softAssert.assertAll();
    }

    @Test 
    public void postToLoginWithMissingEmail() {
        SoftAssert softAssert = new SoftAssert();
        LoginApiClient loginApiClient = new LoginApiClient();
        Response response = loginApiClient.postToVerifyLogin(Map.of(
            "password", "pressone"
        ));
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 400, 
        "Validating the response code after logging in with missing email.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "Bad request, email or password parameter is missing in POST request.", 
        "Validating the error message after logging in with missing email.");
        softAssert.assertAll();
    }

    @Test 
    public void postToLoginWithMissingPassword() {
        SoftAssert softAssert = new SoftAssert();
        LoginApiClient loginApiClient = new LoginApiClient();
        Response response = loginApiClient.postToVerifyLogin(Map.of(
            "email", "tt@hotmail.com"
        ));
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 400, 
        "Validating the response code after logging in with missing password.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "Bad request, email or password parameter is missing in POST request.", 
        "Validating the error message after logging in with missing password.");
        softAssert.assertAll();
    }

    @Test 
    public void postToLoginWithInvalidCredentials() {
        SoftAssert softAssert = new SoftAssert();
        LoginApiClient loginApiClient = new LoginApiClient();
        Response response = loginApiClient.postToVerifyLogin(Map.of(
            "email", "invalid@example.com",
            "password", "invalidpassword"
        ));
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 404, 
        "Validating the response code after logging in with invalid credentials.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "User not found!", 
        "Validating the error message after logging in with invalid credentials.");
        softAssert.assertAll();
    }

    @Test 
    public void deleteToLogin() {
        SoftAssert softAssert = new SoftAssert();
        LoginApiClient loginApiClient = new LoginApiClient();
        Response response = loginApiClient.deleteToVerifyLogin();
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 405, 
        "Validating the response code after trying to delete login.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "This request method is not supported.", 
        "Validating the error message after trying to delete login.");
        softAssert.assertAll();
    }

}
