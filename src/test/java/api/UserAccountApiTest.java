package api;

import java.util.Map;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.api.client.UserAccountApiClient;

import base.BaseTest;
import io.restassured.response.Response;

public class UserAccountApiTest extends BaseTest {
    
    @Test 
    public void postToCreateAccount() {
        SoftAssert softAssert = new SoftAssert();
        UserAccountApiClient userAccountApiClient = new UserAccountApiClient();
        Map<String, Object> requestBody = Map.ofEntries(
            Map.entry("name", "Johny Doe"),
            Map.entry("email", "james.john@example.com"),
            Map.entry("password", "securePassword123"),
            Map.entry("title", "Mr"),
            Map.entry("birth_date", "10"),
            Map.entry("birth_month", "May"),
            Map.entry("birth_year", "1990"),
            Map.entry("firstname", "John"),
            Map.entry("lastname", "Doe"),
            Map.entry("company", "Example Company"),
            Map.entry("address1", "123 Main Street"),
            Map.entry("address2", "Apt 4B"),
            Map.entry("country", "United States"),
            Map.entry("zipcode", "12345"),
            Map.entry("state", "California"),
            Map.entry("city", "Los Angeles"),
            Map.entry("mobile_number", "5551234567")
        );
        Response response = userAccountApiClient.postToCreateUser(requestBody);
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 201, 
        "Validating the response code after creating a user account.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "User created!", 
        "Validating the success message after creating a user account.");
        softAssert.assertAll();
    }

    @Test 
    public void postToCreateAccountWithMissingFields() {
        SoftAssert softAssert = new SoftAssert();
        UserAccountApiClient userAccountApiClient = new UserAccountApiClient();
        Map<String, Object> requestBody = Map.of(
            "name", "Jane Doe",
            "email", "jane.doe@example.com"
        );
        Response response = userAccountApiClient.postToCreateUser(requestBody);
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 400, 
        "Validating the response code after creating a user account with missing fields.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        boolean isBadRequest = message.contains("Bad request");
        boolean parameterMissing = message.contains("parameter is missing");
        softAssert.assertTrue(isBadRequest && parameterMissing, 
        "Validating that the error message indicates a bad request due to missing parameter.");
        // softAssert.assertEquals(message, "Bad request, " + "password" +
        // " parameter is missing in POST request.", 
        // "Validating the error message after creating a user account with missing fields.");
        softAssert.assertAll();
    }

    @Test 
    public void postToCreateAccountWithExistingEmail() {
        SoftAssert softAssert = new SoftAssert();
        UserAccountApiClient userAccountApiClient = new UserAccountApiClient();
        Map<String, Object> requestBody = Map.ofEntries(
            Map.entry("name", "Existing User"),
            Map.entry("email", "john.doe@example.com"),
            Map.entry("password", "anotherPassword123"), 
            Map.entry("title", "Mr"),
            Map.entry("birth_date", "16"),
            Map.entry("birth_month", "April"),
            Map.entry("birth_year", "1990"),
            Map.entry("firstname", "John"),
            Map.entry("lastname", "Doe"),
            Map.entry("company", "Example Company"),
            Map.entry("address1", "123 Main Street"),
            Map.entry("address2", "Apt 4B"),
            Map.entry("country", "United States"),
            Map.entry("zipcode", "12345"),
            Map.entry("state", "California"),
            Map.entry("city", "Los Angeles"),
            Map.entry("mobile_number", "5551234567")
        );
        Response response = userAccountApiClient.postToCreateUser(requestBody);
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 400, 
        "Validating the response code after creating a user account with an existing email.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "Email already exists!", 
        "Validating the error message after creating a user account with an existing email.");
        softAssert.assertAll();
    }

    @Test 
    public void putToUpdateAccount() {
        SoftAssert softAssert = new SoftAssert();
        UserAccountApiClient userAccountApiClient = new UserAccountApiClient();
        Map<String, Object> requestBody = Map.ofEntries(
            Map.entry("name", "Johny Doe"),
            Map.entry("email", "james.john@example.com"),
            Map.entry("password", "securePassword123"),
            Map.entry("title", "Mr."),
            Map.entry("birth_date", "10"),
            Map.entry("birth_month", "May"),
            Map.entry("birth_year", "1990"),
            Map.entry("firstname", "Johny"),
            Map.entry("lastname", "Doe Updated"),
            Map.entry("company", "Example Company Updated"),
            Map.entry("address1", "456 Oak Avenue"),
            Map.entry("address2", "Suite 2C"),
            Map.entry("country", "United States"),
            Map.entry("zipcode", "54321"),
            Map.entry("state", "New York"),
            Map.entry("city", "New York"),
            Map.entry("mobile_number", "5559876543")
        );
        Response response = userAccountApiClient.putToUpdateUser(requestBody);
        response.then().statusCode(200);
        response.then().log().all();
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "User updated!", 
        "Validating the success message after updating a user account.");
        softAssert.assertAll();
    }

    @Test 
    public void deleteToDeleteAccount() {
        SoftAssert softAssert = new SoftAssert();
        UserAccountApiClient userAccountApiClient = new UserAccountApiClient();
        Map<String, Object> requestBody = Map.of(
            "email", "james.john@example.com", 
            "password", "securePassword123"
        );
        Response response = userAccountApiClient.deleteToDeleteUser(requestBody);
        response.then().statusCode(200);
        response.then().log().all();
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "Account deleted!", 
        "Validating the success message after deleting a user account.");
        softAssert.assertAll();
    }

    @Test 
    public void getUserDetailsByEmail() {
        SoftAssert softAssert = new SoftAssert();
        UserAccountApiClient userAccountApiClient = new UserAccountApiClient();
        String email = "james.john@example.com";
        Response response = userAccountApiClient.getUserAccountDetailByEmail(email);
        response.then().statusCode(200);
        response.then().log().all();
        Map<String, Object> user = response.jsonPath().getMap("user");
        softAssert.assertNotNull(user, "Validating that the user object is present in the response.");
        if (user != null) {
            System.out.println("User details: " + user);
            softAssert.assertTrue(user.containsKey("id"), "Validating the user ID is present.");
            Map<String, String> expectedUserDetails = Map.ofEntries(
                Map.entry("name", "Johny Doe"),
                Map.entry("email", email),
                Map.entry("title", "Mr."),
                Map.entry("birth_day", "10"),
                Map.entry("birth_month", "May"),
                Map.entry("birth_year", "1990"),
                Map.entry("first_name", "Johny"),
                Map.entry("last_name", "Doe Updated"),
                Map.entry("company", "Example Company Updated"),
                Map.entry("address1", "456 Oak Avenue"),
                Map.entry("address2", "Suite 2C"),
                Map.entry("country", "United States"),
                Map.entry("zipcode", "54321"),
                Map.entry("state", "New York"),
                Map.entry("city", "New York")
            );
            expectedUserDetails.forEach((field, expectedValue) ->
                    softAssert.assertEquals(user.get(field), expectedValue,
                            "Validating returned user field: " + field));
        }
        softAssert.assertAll();
    }

}