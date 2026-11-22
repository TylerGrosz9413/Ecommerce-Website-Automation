package ui;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.pages.CategorySubcategoryPage;

import base.BaseTest;

public class ProductCategoryTest extends BaseTest {

    @DataProvider(name = "categories")
    public Object[][] categories() {
        return new Object[][]{
            {"WOMEN"}, 
            {"MEN"}, 
            {"KIDS"}
        };
    }

    @Test(dataProvider = "categories")
    public void verifyProductCategory(String category) {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        if (category.equalsIgnoreCase("women")) {
            homePage.clickWomenCategoryHeaderToggle();
            CategorySubcategoryPage categorySubcategoryPage = homePage.clickTopsSubCategoryLink();
            String categorySubcategoryHeader = categorySubcategoryPage.getCategorySubcategoryHeaderText();
            softAssert.assertTrue(categorySubcategoryHeader.toLowerCase().contains("women") 
            && categorySubcategoryHeader.toLowerCase().contains("tops"), "Validating correct category header for women tops.");
            categorySubcategoryPage.clickWomenCategoryHeaderToggle();
            categorySubcategoryPage.clickDressSubCategoryLink();
            categorySubcategoryHeader = categorySubcategoryPage.getCategorySubcategoryHeaderText();
            softAssert.assertTrue(categorySubcategoryHeader.toLowerCase().contains("women") 
            && categorySubcategoryHeader.toLowerCase().contains("dress"), "Validating correct category header for women dress.");
            categorySubcategoryPage.clickWomenCategoryHeaderToggle();
            categorySubcategoryPage.clickSareeSubCategoryLink();
            categorySubcategoryHeader = categorySubcategoryPage.getCategorySubcategoryHeaderText();
            softAssert.assertTrue(categorySubcategoryHeader.toLowerCase().contains("women") 
            && categorySubcategoryHeader.toLowerCase().contains("saree"), "Validating correct category header for women saree.");
        } else if (category.equalsIgnoreCase("men")) {
            homePage.clickMenCategoryHeaderToggle();
            CategorySubcategoryPage categorySubcategoryPage = homePage.clickTShirtsSubCategoryLink();
            String categorySubcategoryHeader = categorySubcategoryPage.getCategorySubcategoryHeaderText();
            softAssert.assertTrue(categorySubcategoryHeader.toLowerCase().contains("men") 
            && categorySubcategoryHeader.toLowerCase().contains("tshirts"), "Validating correct category header for men t-shirts.");
            categorySubcategoryPage.clickMenCategoryHeaderToggle();
            categorySubcategoryPage = homePage.clickJeansSubCategoryLink();
            categorySubcategoryHeader = categorySubcategoryPage.getCategorySubcategoryHeaderText();
            softAssert.assertTrue(categorySubcategoryHeader.toLowerCase().contains("men") 
            && categorySubcategoryHeader.toLowerCase().contains("jeans"), "Validating correct category header for men jeans.");
        } else if (category.equalsIgnoreCase("kids")) {
            homePage.clickKidsCategoryHeaderToggle();
            CategorySubcategoryPage categorySubcategoryPage = homePage.clickKidsDressSubCategoryLink();
            String categorySubcategoryHeader = categorySubcategoryPage.getCategorySubcategoryHeaderText();
            softAssert.assertTrue(categorySubcategoryHeader.toLowerCase().contains("kids") 
            && categorySubcategoryHeader.toLowerCase().contains("dress"), "Validating correct category header for kids dress.");
            categorySubcategoryPage.clickKidsCategoryHeaderToggle();
            categorySubcategoryPage.clickTopsTShirtsSubCategoryLink();
            categorySubcategoryHeader = categorySubcategoryPage.getCategorySubcategoryHeaderText();
            softAssert.assertTrue(categorySubcategoryHeader.toLowerCase().contains("kids") 
            && categorySubcategoryHeader.toLowerCase().contains("tops & shirts"), "Validating correct category header for kids tops and shirts.");
        }

        softAssert.assertAll();
    }
    
}
