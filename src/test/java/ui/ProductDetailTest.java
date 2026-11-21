package ui;

import java.util.List;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.pages.ProductCatalog;
import com.project.pages.ProductDetail;

import base.BaseTest;

public class ProductDetailTest extends BaseTest {
    
    @Test 
    public void verifyAllProductsAndProductDetailPage() {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        boolean isHomePagePresent = homePage.isHomePageDisplayed();
        softAssert.assertTrue(isHomePagePresent, "Validating home page is present.");
        ProductCatalog productCatalog = homePage.clickProductsLink();
        boolean isProductCatalogPageDisplayed = productCatalog.isProductCatalogPageDisplayed();
        softAssert.assertTrue(isProductCatalogPageDisplayed, "Validating product catalog page is displayed.");
        boolean productListVisible = productCatalog.isProductsListVisible();
        softAssert.assertTrue(productListVisible, "Validating at least one product is displayed on page.");
        List<String> productNames = productCatalog.getProductNamesBeforeHover();
        String productNameOnCatalogPage = productNames.get(0);
        int productPriceOnCatalogPage = productCatalog.getProductPriceBeforeHover(productNameOnCatalogPage);
        ProductDetail productDetail = productCatalog.clickViewProductLink(productNameOnCatalogPage);
        String productName = productDetail.getProductName();
        String productCategory = productDetail.getProductCategory();
        int productPrice = productDetail.getProductPrice();
        String productAvailability = productDetail.getProductAvailability();
        String productCondition = productDetail.getProductCondition();
        String productBrand = productDetail.getProductBrand();
        softAssert.assertNotNull(productName, "Validating 'productName' is not null");
        softAssert.assertNotNull(productCategory, "Validating 'productCategory' is not null");
        softAssert.assertTrue(productPrice > 0, "Validating 'productPrice' is greater than 0");
        softAssert.assertNotNull(productAvailability, "Validating 'productAvailability' is not null");
        softAssert.assertNotNull(productCondition, "Validating 'productCondition' is not null");
        softAssert.assertNotNull(productBrand, "Validating 'productBrand' is not null");
        softAssert.assertEquals(productName, productNameOnCatalogPage, 
            "Validating product name on product detail page matches product name on catalog page."
        );
        softAssert.assertTrue(productPrice == productPriceOnCatalogPage, 
            "Validating product price on product detail page matches product price on catalog page."
        );
        softAssert.assertAll();
    }

    @Test 
    public void addReviewOnProduct() {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        boolean isHomePagePresent = homePage.isHomePageDisplayed();
        softAssert.assertTrue(isHomePagePresent, "Validating home page is present.");
        ProductCatalog productCatalog = homePage.clickProductsLink();
        boolean isProductCatalogPageDisplayed = productCatalog.isProductCatalogPageDisplayed();
        softAssert.assertTrue(isProductCatalogPageDisplayed, "Validating product catalog page is displayed.");
        ProductDetail productDetail = productCatalog.clickViewProductLink("Men Tshirt");
        String productReviewHeaderText = productDetail.getProductReviewHeaderText();
        softAssert.assertEquals(productReviewHeaderText, "WRITE YOUR REVIEW", 
            "Validating product review header 'Write Your Review' is visible");
        String productReview = "This product is really great, it is the perfect fit and looks great.";
        productDetail.submitProductReview("Jim", "JimT@email.com", productReview);
        String productReviewSuccessMessage = productDetail.getProductReviewSuccessMessage();
        softAssert.assertEquals(productReviewSuccessMessage, "Thank you for your review.", 
            "Validating product review success message.");
        softAssert.assertAll();
    }

}
