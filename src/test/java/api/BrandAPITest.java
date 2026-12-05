package api;

import java.util.List;
import java.util.Map;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.api.client.BrandApiClient;

import base.BaseTest;
import io.restassured.response.Response;

public class BrandAPITest extends BaseTest {

    private static final List<String> EXPECTED_BRANDS = List.of(
            "Polo",
            "H&M",
            "Madame",
            "Mast & Harbour",
            "Babyhug",
            "Allen Solly Junior",
            "Kookie Kids",
            "Biba"
    );

    @Test 
    public void getAllBrands() {
        SoftAssert softAssert = new SoftAssert();
        BrandApiClient brandApiClient = new BrandApiClient();
        Response response = brandApiClient.getAllBrands();
        response.then().statusCode(200);
        response.then().log().all();
        List<Map<String, Object>> brands = response.jsonPath().getList("brands");
        System.out.println("Expected brands count: " + EXPECTED_BRANDS.size());
        System.out.println("Total brands from API: " + brands.size());
        softAssert.assertEquals(brands.size(), 34, "Validating brand entries count.");
        for (Map<String, Object> brand : brands) {
            String brandName = (String) brand.get("brand");
            System.out.println("Brand: " + brandName);
            softAssert.assertTrue(EXPECTED_BRANDS.contains(brandName),
                    "Validating brand " + brandName + " is present in expected brands.");
        }
        List<String> distinctBrandsFromApi = brands.stream()
                .map(brand -> (String) brand.get("brand"))
                .distinct()
                .toList();
        System.out.println("Unique brands from API: " + distinctBrandsFromApi);
        softAssert.assertEquals(distinctBrandsFromApi.size(), EXPECTED_BRANDS.size(), "Validating number of unique brands.");
        softAssert.assertAll();
    }

    @Test 
    public void putToAllBrands() {
        SoftAssert softAssert = new SoftAssert();
        BrandApiClient brandApiClient = new BrandApiClient();
        Map<String, Object> requestBody = Map.of(
            "id", 10,
            "brand", "New Brand"
        );
        Response response = brandApiClient.putToAllBrands(requestBody);
        response.then().statusCode(200);
        response.then().log().all();
        int responseCode = response.jsonPath().getInt("responseCode");
        System.out.println("Response code: " + responseCode);
        softAssert.assertEquals(responseCode, 405, 
        "Validating the response code after putting to all brands.");
        String message = response.jsonPath().getString("message");
        System.out.println("Response message: " + message);
        softAssert.assertEquals(message, "This request method is not supported.", 
        "Validating the error message after trying to update a brand.");
        softAssert.assertAll();
    }
    
}
