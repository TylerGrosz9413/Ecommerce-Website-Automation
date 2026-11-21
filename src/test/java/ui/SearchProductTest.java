package ui;

import java.util.ArrayList;
import java.util.List;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.pages.CartPage;
import com.project.pages.LoginSignUp;
import com.project.pages.ProductCatalog;

import base.BaseTest;

public class SearchProductTest extends BaseTest {
    
    @Test 
    public void searchProduct() {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        boolean isHomePagePresent = homePage.isHomePageDisplayed();
        softAssert.assertTrue(isHomePagePresent, "Validating home page is present.");
        ProductCatalog productCatalog = homePage.clickProductsLink();
        boolean isProductCatalogPageDisplayed = productCatalog.isProductCatalogPageDisplayed();
        softAssert.assertTrue(isProductCatalogPageDisplayed, "Validating product catalog page is displayed.");
        List<String> productNamesBeforeSearch = productCatalog.getProductNamesBeforeHover();
        String productSearch = "blue";
        productCatalog.searchProduct(productSearch);
        String productsHeader = productCatalog.getProductsHeaderText();
        softAssert.assertEquals(productsHeader, "SEARCHED PRODUCTS", 
            "Validating products header shows 'SEARCHED PRODUCTS'"
        );
        
        List<String> matchingProducts = new ArrayList<>();
        for (String name : productNamesBeforeSearch) {
            if (name.toLowerCase().contains(productSearch.toLowerCase())) {
                matchingProducts.add(name);
            }
        }
        List<String> productNamesAfterSearch = productCatalog.getProductNamesBeforeHover();
        softAssert.assertEquals(matchingProducts.size(), productNamesAfterSearch.size(), 
        "Validating number of matching products for the product search");
        for (String product : matchingProducts) {
            if (productNamesAfterSearch.contains(product)) {
                softAssert.assertTrue(true, product + " correctly appears in search");
            } else {
                softAssert.assertFalse(true, product + " doesn't appear in search but should");
            }
        }

        for (String product : productNamesBeforeSearch) {
            if (!matchingProducts.contains(product) && productNamesAfterSearch.contains(product)) {
                softAssert.assertFalse(true, product + " appears in search but shouldn't");
            }
        }
        softAssert.assertAll();
    }

    @Test 
    public void searchProductsAndVerifyCartAfterLogin() {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        boolean isHomePagePresent = homePage.isHomePageDisplayed();
        softAssert.assertTrue(isHomePagePresent, "Validating home page is present.");
        ProductCatalog productCatalog = homePage.clickProductsLink();
        boolean isProductCatalogPageDisplayed = productCatalog.isProductCatalogPageDisplayed();
        softAssert.assertTrue(isProductCatalogPageDisplayed, "Validating product catalog page is displayed.");
        List<String> productNamesBeforeSearch = productCatalog.getProductNamesBeforeHover();
        String productSearch = "t-shirt";
        productCatalog.searchProduct(productSearch);
        String productsHeader = productCatalog.getProductsHeaderText();
        softAssert.assertEquals(productsHeader, "SEARCHED PRODUCTS", 
            "Validating products header shows 'SEARCHED PRODUCTS'"
        );
        List<String> matchingProducts = new ArrayList<>();
        for (String name : productNamesBeforeSearch) {
            if (name.toLowerCase().contains(productSearch.toLowerCase())) {
                matchingProducts.add(name);
            }
        }
        List<String> productNamesAfterSearch = productCatalog.getProductNamesBeforeHover();
        softAssert.assertEquals(matchingProducts.size(), productNamesAfterSearch.size(), 
        "Validating number of matching products for the product search");
        for (String product : matchingProducts) {
            if (productNamesAfterSearch.contains(product)) {
                softAssert.assertTrue(true, product + " correctly appears in search");
            } else {
                softAssert.assertFalse(true, product + " doesn't appear in search but should");
            }
        }
        for (String product : productNamesBeforeSearch) {
            if (!matchingProducts.contains(product) && productNamesAfterSearch.contains(product)) {
                softAssert.assertFalse(true, product + " appears in search but shouldn't");
            }
        }

        for (String product : productNamesAfterSearch) {
            productCatalog.addProductToCartHover(product);
            productCatalog.clickContinueShoppingInAddedToCartPopUp();
        }
        CartPage cartPage = productCatalog.clickCartLink();
        List<String> productsInCart = cartPage.getProductNames();
        softAssert.assertEquals(productNamesAfterSearch.size(), productsInCart.size(), 
        "Validating number of products in cart matches number products added to cart.");
        for (String product : productNamesAfterSearch) {
            if (productsInCart.contains(product)) {
                softAssert.assertTrue(true, product + " is correctly in cart");
            } else {
                softAssert.assertFalse(true, product + " is not in cart but should be");
            }
        }
        LoginSignUp loginSignUp = cartPage.clickSignUpLoginLink();
        loginSignUp.login("name2777@email.com", "pass44");
        homePage.clickCartLink();
        productsInCart = cartPage.getProductNames();
        for (String product : productNamesAfterSearch) {
            if (productsInCart.contains(product)) {
                softAssert.assertTrue(true, product + " is correctly in cart");
            } else {
                softAssert.assertFalse(true, product + " is not in cart but should be");
            }
        }
        softAssert.assertAll();
    }

}
