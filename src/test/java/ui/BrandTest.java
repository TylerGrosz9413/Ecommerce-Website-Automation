package ui;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.pages.BrandsPage;
import com.project.pages.ProductCatalog;

import base.BaseTest;

public class BrandTest extends BaseTest {

    @DataProvider(name = "brands")
    public Object[][] brands() {
        return new Object[][]{
            {"polo"},
            {"h&m"},
            {"madame"},
            {"mast & harbour"}, 
            {"babyhug"}, 
            {"allen solly junior"}, 
            {"kookie kids"}, 
            {"biba"}
        };
    }
    
    @Test(dataProvider = "brands")
    public void verifyBrandProducts(String brand) {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        ProductCatalog productCatalog = homePage.clickProductsLink();
        BrandsPage brandsPage = productCatalog.clickBabyHugBrandLink();
        String productBrandHeader = "";
        boolean brandsPageDisplayed = false;
        switch (brand.toLowerCase()) {
            case "polo":
                brandsPage.clickPoloBrandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

            case "h&m":
                brandsPage.clickHMBandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

            case "madame":
                brandsPage.clickMadameBrandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

            case "mast & harbour":
                brandsPage.clickMastHarbourBrandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

            case "babyhug":
                brandsPage.clickBabyHugBrandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

            case "allen solly junior":
                brandsPage.clickAllenSollyJrBrandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

            case "kookie kids":
                brandsPage.clickKookieKidsBrandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

            case "biba":
                brandsPage.clickBibaBrandLink();
                brandsPageDisplayed = brandsPage.isBrandsPageDisplayed();
                softAssert.assertTrue(brandsPageDisplayed, "Validating brands page is displayed.");
                productBrandHeader = brandsPage.getBrandHeaderText();
                softAssert.assertTrue((productBrandHeader.toLowerCase().contains("brand") 
                && productBrandHeader.toLowerCase().contains(brand)), "Validating correct brand header is present for " + brand);
                break;

        }
        softAssert.assertAll();
    }

}
