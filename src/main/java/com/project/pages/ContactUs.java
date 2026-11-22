package com.project.pages;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ContactUs extends BasePage {
    WebDriver driver;

    public ContactUs(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy (css = "div.col-sm-12 h2.title.text-center")
    private WebElement contactUsHeader;

    @FindBy (css = "div.contact-form h2.title.text-center")
    private WebElement getInTouchHeader;

    @FindBy (css = "input[name='name']")
    private WebElement nameInput;

    @FindBy (css = "input[name='email']")
    private WebElement emailInput;

    @FindBy (css = "input[name='subject']")
    private WebElement subjectInput;

    @FindBy (css = "textarea[name='message']")
    private WebElement messageInput;

    @FindBy (css = "input[name='upload_file']")
    private WebElement uploadFileInput;

    @FindBy (css = "input[name='submit']")
    private WebElement submitButton;

    private @FindBy (css = "a[href='mailto:feedback@automationexercise.com']")
    WebElement feedbackEmailLink;

    private final By successMessage = By.cssSelector(".alert-success");
    private final By homeButton = By.cssSelector(".btn-success");

    public String getContactUsHeaderText() {
        waitForWebElementToAppear(contactUsHeader);
        return contactUsHeader.getText();
    }

    public String getGetInTouchHeaderText() {
        waitForWebElementToAppear(getInTouchHeader);
        return getInTouchHeader.getText();
    }

    public String getInvalidOrEmptyEmailMessage() {
        waitForWebElementToAppear(emailInput);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Object message = js.executeScript("return arguments[0].validationMessage;", emailInput);

        if (!(message instanceof String) || ((String) message).isBlank()) {
            throw new IllegalStateException("The email field has no validation message.");
        }

        return (String) message;
    }

    // public String getContactUsEmailNoAtSymbolMessage() {
    //     waitForWebElementToAppear(emailInput);
    //     JavascriptExecutor js = (JavascriptExecutor) driver;
    //     Object message = js.executeScript("return arguments[0].validationMessage;", emailInput);

    //     if (!(message instanceof String) || ((String) message).isBlank()) {
    //         throw new IllegalStateException("The email field has no validation message.");
    //     }

    //     return (String) message;
    // }

    public void fillForm(String name, String email, String subject, String message) {
        waitForWebElementToAppear(nameInput);
        nameInput.sendKeys(name);
        emailInput.sendKeys(email);
        subjectInput.sendKeys(subject);
        messageInput.sendKeys(message);
    }

    public void getSuccessMessageText() {
        waitForElementToAppear(successMessage);
        String successMessageText = driver.findElement(successMessage).getText();
        System.out.println("Success message text: " + successMessageText);
    }

    public void enterEmail(String email) {
        waitForWebElementToAppear(emailInput);
        emailInput.sendKeys(email);
    }

    public void clickSubmitButton() {
        waitForWebElementToBeClickable(submitButton);
        submitButton.click();
    }

    public void uploadFile(String filePath) throws IOException {
        waitForWebElementToBeClickable(uploadFileInput);
        // uploadFileInput.click(); //click in autoIT script or send keys

        // try {
        //     Thread.sleep(1000);
        // } catch (InterruptedException e) {
        //     Thread.currentThread().interrupt();
        //     throw new IllegalStateException("Interrupted while waiting for the upload dialog to appear.", e);
        // }
        Path absolutePath = Path.of(filePath).toAbsolutePath();

        if (!Files.isRegularFile(absolutePath)) {
            throw new IOException("Upload file not found: " + absolutePath);
        }

        //String autoItExecutablePath = "src\\main\\resources\\AutoIT\\UploadFile.exe";
        // String autoItExecutablePath = filePath;
        // String[] autoItExecutablePathArray = filePath.split(" ");
        // Runtime.getRuntime().exec(autoItExecutablePathArray);
        uploadFileInput.sendKeys(absolutePath.toString());
    }

    public void submitFormAndAcceptAlert() {
        waitForWebElementToBeClickable(submitButton);
        submitButton.click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        String alertText = alert.getText();
        System.out.println("Alert text: " + alertText);

        // Verify expected message
        if (!alertText.equals("Press OK to proceed!")) {
            throw new AssertionError("Unexpected alert text: " + alertText);
        }

        alert.accept(); // Click OK
    }

    public boolean isHomeButtonDisplayed() {
        waitForElementToAppear(homeButton);
        return driver.findElement(homeButton).isDisplayed();
    }

    public void clickFeedbackEmailLink() {
        waitForWebElementToBeClickable(feedbackEmailLink);
        feedbackEmailLink.click();
    }

    public HomePage clickHomeButton() {
        waitForElementToBeClickable(homeButton);
        driver.findElement(homeButton).click();
        return new HomePage(driver);
    }

}
