package com.project.pages;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductCatalog extends BasePage {
    WebDriver driver;

    ProductCatalog(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy (css = "#search_product")
    private WebElement searchProductInput;

    @FindBy (css = "#submit_search")
    private WebElement searchProductButton;

    @FindBy (css = "a[href='#Women']")
    private WebElement womenCategoryHeaderToggle;

    @FindBy (css = "a[href='#Women'] i.fa-plus")
    private WebElement womenCategoryPlusSignToggle;

    @FindBy (css = "a[href='#Men']")
    private WebElement menCategoryHeaderToggle;

    @FindBy (css = "a[href='#Men'] i.fa-plus")
    private WebElement menCategoryPlusSignToggle;

    @FindBy (css = "a[href='#Kids']")
    private WebElement kidsCategoryHeaderToggle;

    @FindBy (css = "a[href='#Kids'] i.fa-plus")
    private WebElement kidsCategoryPlusSignToggle;

    @FindBy (css = "a[href*='/brand products/Polo']")
    private WebElement poloBrandLink;

    @FindBy (css = "a[href*='/brand products/H&M']")
    private WebElement hmBrandlink;

    @FindBy (css = "a[href*='/brand products/Madame']")
    private WebElement madameBrandLink;

    @FindBy (css = "a[href*='/brand products/Mast & Harbour']")
    private WebElement mastHarbourBrandLink;

    @FindBy (css = "a[href*='/brand products/Babyhug']")
    private WebElement babyHugBrandLink;

    @FindBy (css = "a[href*='/brand products/Allen Solly Junior']")
    private WebElement allenSollyJrBrandLink;

    @FindBy (css = "a[href*='/brand products/Kookie Kids']")
    private WebElement kookieKidsBrandLink;

    @FindBy (css = "a[href*='/brand products/Biba']")
    private WebElement bibaBrandLink;

    @FindBy (css = "div.category-products a[data-toggle='collapse']")
    private List<WebElement> categoryToggles;

    @FindBy (css = "div.features_items > div.col-sm-4")
    private List<WebElement> productCards;

    @FindBy (css = "ul.nav > li")
    private List<WebElement> brandLinks;

    private final By productsHeader = By.cssSelector(".features_items > h2.title");
    private final By subCategoties = By.cssSelector("a[data-toggle='collapse'] li a");
    private final By addToCartLinkHover = By.cssSelector("a.add-to-cart");
    private final By productCard = By.cssSelector("div.productinfo");
    private final By viewProductLink = By.cssSelector("a[href*='/product_details/']");
    private final By productPriceBeforeHover = By.cssSelector("div.features_items div.productinfo > h2");
    private final By productNameBeforeHover = By.cssSelector("div.productinfo > p");
    private final By productPriceHover = By.cssSelector("div.product-overlay div.overlay-content > h2");
    private final By productNameHover = By.cssSelector("div.product-overlay div.overlay-content > p");
    private final By addedToCartPopUp = By.cssSelector("div.modal-content");
    private final By viewCartAddedToCartPopUp = By.cssSelector("div.modal-content a[href='/view_cart']");
    private final By continueShoppingAddedToCartPopUp = By.cssSelector("div.modal-content button.btn-success");
    private final By addedToCartHeader = By.cssSelector("div.modal-content h4.modal-title");
    private final By addedToCartMessage = By.cssSelector("div.modal-content p");
    private final By dressSubCategoryLink = By.cssSelector("a[href='/category_products/1']");
    private final By topsSubCategoryLink = By.cssSelector("a[href='/category_products/2']");
    private final By sareeSubCategoryLink = By.cssSelector("a[href='/category_products/7']");
    private final By tShirtsSubCategoryLink = By.cssSelector("a[href='/category_products/3']");
    private final By jeansSubCategoryLink = By.cssSelector("a[href='/category_products/6']");
    private final By kidsDressSubCategoryLink = By.cssSelector("a[href='/category_products/4']");
    private final By topsTShirtsSubCategoryLink = By.cssSelector("a[href='/category_products/5']");

    //WebElement dress = driver.findElement(By.xpath("//div[contains(.,'Dress')]"));

    public String getProductsHeaderText() {
        waitForElementToAppear(productsHeader);
        return driver.findElement(productsHeader).getText();
    }

    public boolean isProductCatalogPageDisplayed() {
        return (driver.findElement(productsHeader).isDisplayed() && 
    getProductsHeaderText().equals("ALL PRODUCTS"));
    }

    public void clickWomenCategoryHeaderToggle() {
        waitForWebElementToBeClickable(womenCategoryHeaderToggle);
        womenCategoryHeaderToggle.click();
    }

    public void clickMenCategoryHeaderToggle() {
        waitForWebElementToBeClickable(menCategoryHeaderToggle);
        menCategoryHeaderToggle.click();
    }

    public void clickKidsCategoryHeaderToggle() {
        waitForWebElementToBeClickable(kidsCategoryHeaderToggle);
        kidsCategoryHeaderToggle.click();
    }

    public BrandsPage clickPoloBrandLink() {
        waitForWebElementToBeClickable(poloBrandLink);
        poloBrandLink.click();
        return new BrandsPage(driver);
    }

    public BrandsPage clickHMBandLink() {
        waitForWebElementToBeClickable(hmBrandlink);
        hmBrandlink.click();
        return new BrandsPage(driver);
    }

    public BrandsPage clickMadameBrandLink() {
        waitForWebElementToBeClickable(madameBrandLink);
        madameBrandLink.click();
        return new BrandsPage(driver);
    }

    public BrandsPage clickMastHarbourBrandLink() {
        waitForWebElementToBeClickable(mastHarbourBrandLink);
        mastHarbourBrandLink.click();
        return new BrandsPage(driver);
    }

    public BrandsPage clickBabyHugBrandLink() {
        waitForWebElementToBeClickable(babyHugBrandLink);
        babyHugBrandLink.click();
        return new BrandsPage(driver);
    }

    public BrandsPage clickAllenSollyJrBrandLink() {
        waitForWebElementToBeClickable(allenSollyJrBrandLink);
        allenSollyJrBrandLink.click();
        return new BrandsPage(driver);
    }

    public BrandsPage clickKookieKidsBrandLink() {
        waitForWebElementToBeClickable(kookieKidsBrandLink);
        kookieKidsBrandLink.click();
        return new BrandsPage(driver);
    }

    public BrandsPage clickBibaBrandLink() {
        waitForWebElementToBeClickable(bibaBrandLink);
        bibaBrandLink.click();
        return new BrandsPage(driver);
    }

    public CategorySubcategoryPage clickDressSubCategoryLink() {
        waitForElementToBeClickable(dressSubCategoryLink);
        driver.findElement(dressSubCategoryLink).click();
        return new CategorySubcategoryPage(driver);
    }

    public CategorySubcategoryPage clickTopsSubCategoryLink() {
        waitForElementToBeClickable(topsSubCategoryLink);
        driver.findElement(topsSubCategoryLink).click();
        return new CategorySubcategoryPage(driver);
    }

    public CategorySubcategoryPage clickSareeSubCategoryLink() {
        waitForElementToBeClickable(sareeSubCategoryLink);
        driver.findElement(sareeSubCategoryLink).click();
        return new CategorySubcategoryPage(driver);
    }

    public CategorySubcategoryPage clickTShirtsSubCategoryLink() {
        waitForElementToBeClickable(tShirtsSubCategoryLink);
        driver.findElement(tShirtsSubCategoryLink).click();
        return new CategorySubcategoryPage(driver);
    }

    public CategorySubcategoryPage clickJeansSubCategoryLink() {
        waitForElementToBeClickable(jeansSubCategoryLink);
        driver.findElement(jeansSubCategoryLink).click();
        return new CategorySubcategoryPage(driver);
    }

    public CategorySubcategoryPage clickKidsDressSubCategoryLink() {
        waitForElementToBeClickable(kidsDressSubCategoryLink);
        driver.findElement(kidsDressSubCategoryLink).click();
        return new CategorySubcategoryPage(driver);
    }

    public CategorySubcategoryPage clickTopsTShirtsSubCategoryLink() {
        waitForElementToBeClickable(topsTShirtsSubCategoryLink);
        driver.findElement(topsTShirtsSubCategoryLink).click();
        return new CategorySubcategoryPage(driver);
    }

    public List<String> getProductNamesBeforeHover() {
        waitForWebElementToAppear(productCards.get(0)); // Wait for at least one product card to appear
        List<String> namesList = new ArrayList<>();
        for (WebElement card : productCards) {
            namesList.add(card.findElement(productNameBeforeHover).getText());
        }
        //return driver.findElements(productNameBeforeHover);
        return namesList;
    }

    public List<Integer> getProductPricesBeforeHover() {
        waitForWebElementToAppear(productCards.get(0)); // Wait for at least one product card to appear
        return productCards.stream()
                .map(card -> Integer.parseInt(
                        card.findElement(productPriceBeforeHover).getText().replaceAll("\\D", "")))
                .toList();
    }

    public int getProductPriceBeforeHover(String productName) {
        waitForWebElementToAppear(productCards.get(0));
        for (WebElement card : productCards) {
            if (card.findElement(productNameBeforeHover).getText().equals(productName)) {
                return Integer.parseInt(card.findElement(productPriceBeforeHover).getText().replaceAll("\\D", ""));
            }
        }
        throw new IllegalArgumentException("Product not found: " + productName);
    }

    public void searchProduct(String productName) {
        waitForWebElementToAppear(searchProductInput);
        searchProductInput.clear();
        searchProductInput.sendKeys(productName);
        waitForWebElementToBeClickable(searchProductButton);
        searchProductButton.click();
    }

    public String getAddedToCartHeaderText() {
        waitForElementToAppear(addedToCartPopUp);
        WebElement addedToCartHeaderElement = driver.findElement(addedToCartHeader);
        return addedToCartHeaderElement.getText();
    }

    public String getAddedToCartMessageText() {
        waitForElementToAppear(addedToCartPopUp);
        WebElement addedToCartMessageElement = driver.findElement(addedToCartMessage);
        return addedToCartMessageElement.getText();
    }

    public CartPage clickViewCartInAddedToCartPopUp() {
        waitForElementToAppear(addedToCartPopUp);
        WebElement viewCartButton = driver.findElement(viewCartAddedToCartPopUp);
        waitForWebElementToBeClickable(viewCartButton);
        viewCartButton.click();
        return new CartPage(driver);
    }

    public void clickContinueShoppingInAddedToCartPopUp() {
        waitForElementToAppear(addedToCartPopUp);
        WebElement continueShoppingButton = driver.findElement(continueShoppingAddedToCartPopUp);
        continueShoppingButton.click();
    }

    public boolean addedToCartPopUpIsDisplayed() {
        waitForElementToAppear(addedToCartPopUp);
        WebElement addedToCartPopUpElement = driver.findElement(addedToCartPopUp);
        return addedToCartPopUpElement.isDisplayed();
    }

    public String getProductNameHover(String productName) {
        WebElement productCard = hoverOverProductCardByName(productName);
        waitForWebElementToAppear(productCard.findElement(productNameHover));
        WebElement productNameHoverElement = productCard.findElement(productNameHover);
        moveCursorAwayFromProductCard();
        return productNameHoverElement.getText();
    }

    public int getProductPriceHover(String productName) {
        WebElement productCard = hoverOverProductCardByName(productName);
        waitForWebElementToAppear(productCard.findElement(productPriceHover));
        WebElement productPriceHoverElement = productCard.findElement(productPriceHover);
        moveCursorAwayFromProductCard();
        return Integer.parseInt(productPriceHoverElement.getText().replaceAll("\\D", ""));
    }

    public WebElement getProductCard(String productName) {
        waitForWebElementToAppear(productCards.get(0));
        for (WebElement productCard : productCards) {
            if (productCard.findElement(productNameBeforeHover).getText().equalsIgnoreCase(productName)) {
                return productCard;
            }
        }
        throw new NoSuchElementException("Product not found on screen: " + productName);
    }

    public ProductDetail clickViewProductLink(String productName) {
        WebElement productCard = getProductCard(productName);
        waitForWebElementToAppear(productCard);
        WebElement viewProductLinkElement = productCard.findElement(viewProductLink);
        viewProductLinkElement.click();
        return new ProductDetail(driver);
    }
    
    public void addProductToCartHover(String productName) {
        WebElement productCard = hoverOverProductCardByName(productName);
        waitForElementToAppear(addToCartLinkHover);
        WebElement addToCartLink = productCard.findElement(addToCartLinkHover);
        addToCartLink.click();
        moveCursorAwayFromProductCard();
    }

    public WebElement hoverOverProductCardByName(String productName) {
        List<WebElement> productCards2 = driver.findElements(By.cssSelector(".productinfo"));
        waitForWebElementToAppear(productCards.get(0));
        //WebElement product = driver.findElement(
        //By.xpath("//div[contains(@class,'productinfo')]//p[normalize-space()='" + productName + "']"));
        Actions actions = new Actions(driver);
        //actions.moveToElement(product).perform();
        waitForWebElementToAppear(productCards.get(0)); // Wait for at least one product card to appear
         for (WebElement productCard : productCards) {
             //actions.moveToElement(productCard).perform();
             //waitForElementToAppear(productNameBeforeHover);
             //waitForWebElementToAppear(productCard.findElement(productNameHover));
             if (productCard.findElement(productNameBeforeHover).getText().equalsIgnoreCase(productName)) {
                actions.moveToElement(productCard).perform();
                //WebElement addToCartLink = productCard.findElement(addToCartLinkHover);
                //addToCartLink.click();
                return productCard;
             }
            //  WebElement hoveredProductName = productCard.findElement(productNameHover);
            //  if (hoveredProductName.getText().trim().equalsIgnoreCase(productName.trim())) {
            //      return;
            //  }

         }

        throw new NoSuchElementException("Product not found on screen after hover: " + productName);
    }

    public void moveCursorAwayFromProductCard() {
        waitForWebElementToAppear(womenCategoryHeaderToggle);
        new Actions(driver).moveToElement(womenCategoryHeaderToggle).perform();
    }

    public boolean isProductsListVisible() {
        waitForWebElementToAppear(productCards.get(0));
        return productCards.size() > 0 && productCards.get(0).isDisplayed();
    }

}
