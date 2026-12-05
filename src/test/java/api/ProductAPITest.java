package api;

import java.util.List;
import java.util.Map;
import java.util.Objects;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.api.client.ApiClient;

import base.BaseTest;
import io.restassured.response.Response;

public class ProductAPITest extends BaseTest {

    private static final List<Map<String, String>> EXPECTED_PRODUCTS = List.of(
            Map.of("Blue Top", "Rs. 500"),
            Map.of("Men Tshirt", "Rs. 400"),
            Map.of("Sleeveless Dress", "Rs. 1000"),
            Map.of("Stylish Dress", "Rs. 1500"),
            Map.of("Winter Top", "Rs. 600"),
            Map.of("Summer White Top", "Rs. 400"),
            Map.of("Madame Top For Women", "Rs. 1000"),
            Map.of("Fancy Green Top", "Rs. 700"),
            Map.of("Sleeves Printed Top - White", "Rs. 499"),
            Map.of("Half Sleeves Top Schiffli Detailing - Pink", "Rs. 359"),
            Map.of("Frozen Tops For Kids", "Rs. 278"),
            Map.of("Full Sleeves Top Cherry - Pink", "Rs. 679"),
            Map.of("Printed Off Shoulder Top - White", "Rs. 315"),
            Map.of("Sleeves Top and Short - Blue & Pink", "Rs. 478"),
            Map.of("Little Girls Mr. Panda Shirt", "Rs. 1200"),
            Map.of("Sleeveless Unicorn Patch Gown - Pink", "Rs. 1050"),
            Map.of("Cotton Mull Embroidered Dress", "Rs. 1190"),
            Map.of("Blue Cotton Indie Mickey Dress", "Rs. 1530"),
            Map.of("Long Maxi Tulle Fancy Dress Up Outfits -Pink", "Rs. 1600"),
            Map.of("Sleeveless Unicorn Print Fit & Flare Net Dress - Multi", "Rs. 1100"),
            Map.of("Colour Blocked Shirt – Sky Blue", "Rs. 849"),
            Map.of("Pure Cotton V-Neck T-Shirt", "Rs. 1299"),
            Map.of("Green Side Placket Detail T-Shirt", "Rs. 1000"),
            Map.of("Premium Polo T-Shirts", "Rs. 1500"),
            Map.of("Pure Cotton Neon Green Tshirt", "Rs. 850"),
            Map.of("Soft Stretch Jeans", "Rs. 799"),
            Map.of("Regular Fit Straight Jeans", "Rs. 1200"),
            Map.of("Grunt Blue Slim Fit Jeans", "Rs. 1400"),
            Map.of("Rose Pink Embroidered Maxi Dress", "Rs. 2300"),
            Map.of("Cotton Silk Hand Block Print Saree", "Rs. 3000"),
            Map.of("Rust Red Linen Saree", "Rs. 3500"),
            Map.of("Beautiful Peacock Blue Cotton Linen Saree", "Rs. 5000"),
            Map.of("Lace Top For Women", "Rs. 1400"),
            Map.of("GRAPHIC DESIGN MEN T SHIRT - BLUE", "Rs. 1389")
    );
    
    // @DataProvider (name = "expectedProducts") 
    // public Object[][] getExpectedProducts() {
    //     return new Object[][] {
    //         {"Diva - Women Pink Solid Top", 1999.0}
    //     };
    // }

    @Test 
    public void getAllProducts() {
        SoftAssert softAssert = new SoftAssert();
        ApiClient apiClient = new ApiClient();
        Response response = apiClient.get("/productsList");
        response.then().statusCode(200);
        response.then().log().all();
        System.out.println("Expected products count: " + EXPECTED_PRODUCTS.size());
        //response.then()
        //.body("products[0].name", org.hamcrest.Matchers.equalTo("Diva - Women Pink Solid Top"));

        List<Map<String, Object>> products = 
        response.jsonPath().getList("products");
        System.out.println("Total products from API: " + products.size());
        softAssert.assertEquals(products.size(), EXPECTED_PRODUCTS.size(), "Validating product count.");
        for (Map<String, Object> product : products) {
        System.out.println(product.get("name") + " - " + product.get("price"));
        softAssert.assertTrue(EXPECTED_PRODUCTS.stream()
            .anyMatch(expectedProduct ->
            Objects.equals(
            expectedProduct.get(product.get("name")),
            product.get("price"))),
            "Validating product " + product.get("name") + " with price " + product.get("price") + " is present in expected products.");
        }
        softAssert.assertAll();
    }

    @Test 
    public void postToAllProducts() {
        SoftAssert softAssert = new SoftAssert();
        ApiClient apiClient = new ApiClient();
        Map<String, Object> requestBody = Map.of(
            "id", 35,
            "name", "Green T-Shirt",
            "price", "Rs 700",
            "brand", "Polo",
            "category", Map.of(
                "usertype", "Women",
                "category", "Tops"
            )
        );
        Response response = apiClient.postJson("/productsList", requestBody);
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 405, 
        "Validating the response code after posting to all products.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "This request method is not supported.", 
        "Validating the success message after adding a product.");
        softAssert.assertAll();
    }

    @Test 
    public void searchProducts() {
        SoftAssert softAssert = new SoftAssert();
        ApiClient apiClient = new ApiClient();
        String searchTerm = "Top";
        Response response = apiClient.post(
                "/searchProduct",
                Map.of("search_product", searchTerm)
        );
        response.then().statusCode(200);
        response.then().log().all();
        List<Map<String, Object>> products = 
        response.jsonPath().getList("products");
        System.out.println("Total products from API for search term '" + searchTerm + "': " + products.size());
        softAssert.assertTrue(products.size() > 0, "Validating that at least one product is returned for the search term.");
        for (Map<String, Object> product : products) {
            Object categoryValue = product.get("category");
            boolean categoryMatches = categoryValue instanceof Map<?, ?> category
            && category.values().stream()
                .filter(String.class::isInstance)
                .map(String.class::cast)
                .anyMatch(value -> value.toLowerCase().contains(searchTerm.toLowerCase()));
            System.out.println(product.get("name") + " - " + product.get("price"));
            softAssert.assertTrue((((String) product.get("name")).toLowerCase().contains(searchTerm.toLowerCase()) || 
            ((String) product.get("brand")).toLowerCase().contains(searchTerm.toLowerCase()) || categoryMatches), 
                "Validating that product name: " + product.get("name") + " contains the search term.");
        }
        softAssert.assertAll();
    }

    @Test 
    public void searchProductsWithNoResults() {
        SoftAssert softAssert = new SoftAssert();
        ApiClient apiClient = new ApiClient();
        String searchTerm = "NonExistentProduct";
        Response response = apiClient.post(
                "/searchProduct",
                Map.of("search_product", searchTerm)
        );
        response.then().statusCode(200);
        response.then().log().all();
        List<Map<String, Object>> products = 
        response.jsonPath().getList("products");
        System.out.println("Total products from API for search term '" + searchTerm + "': " + products.size());
        softAssert.assertEquals(products.size(), 0, "Validating that no products are returned for the search term.");
        softAssert.assertAll();
    }

    @Test 
    public void searchProductsWithNoSearchTerm() {
        SoftAssert softAssert = new SoftAssert();
        ApiClient apiClient = new ApiClient();
        Response response = apiClient.postWithoutFormParams("/searchProduct");
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 400, 
        "Validating the response code after searching with an empty search term.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "Bad request, search_product parameter is missing in POST request.", 
        "Validating the error message after searching with an empty search term.");
        softAssert.assertAll();
    }


    @Test 
    public void searchProductsWithEmptySearchTerm() {
        SoftAssert softAssert = new SoftAssert();
        ApiClient apiClient = new ApiClient();
        String searchTerm = "";
        Response response = apiClient.post(
                "/searchProduct",
                Map.of("search_product", searchTerm)
        );
        response.then().statusCode(200);
        response.then().log().all();
        List<Map<String, Object>> products = 
        response.jsonPath().getList("products");
        System.out.println("Total products from API for empty search term: " + products.size());
        softAssert.assertEquals(products.size(), EXPECTED_PRODUCTS.size(), "Validating all products are returned for the empty search term.");
        softAssert.assertAll();
    }

}
