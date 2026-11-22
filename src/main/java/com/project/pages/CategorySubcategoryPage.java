package com.project.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CategorySubcategoryPage extends ProductCatalog {
    WebDriver driver;

    public CategorySubcategoryPage(WebDriver driver) {
        super(driver);
        this.driver = driver; 
    }

    private final By categorySubcategoryHeader = By.cssSelector(".features_items > h2.title");
    private final By subCategoryLink = By.cssSelector(".panel-collapse a");

    public String getCategorySubcategoryHeaderText() {
        waitForElementToAppear(categorySubcategoryHeader);
        return driver.findElement(categorySubcategoryHeader).getText();
    }

    public List<String> getAllsubcategories() {
        waitForElementToAppear(categorySubcategoryHeader);
        return driver.findElements(subCategoryLink).stream().map(link -> link.getText()).toList();
    }
    
}
