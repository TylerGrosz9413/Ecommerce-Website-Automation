package ui;

import java.io.IOException;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.project.pages.ContactUs;

import base.BaseTest;

public class ContactUsTest extends BaseTest {
    
    @Test 
    public void submitContactUsForm() throws IOException {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        boolean isHomePagePresent = homePage.isHomePageDisplayed();
        softAssert.assertTrue(isHomePagePresent, "Validating home page is present.");
        ContactUs contactUs = homePage.clickContactUsLink();
        String contactUsHeader = contactUs.getContactUsHeaderText();
        softAssert.assertEquals(contactUsHeader, "CONTACT US", "Valiadting contuct us header.");
        String contactUsGetInTouchHeader = contactUs.getGetInTouchHeaderText();
        softAssert.assertEquals(contactUsGetInTouchHeader, "GET IN TOUCH", 
            "Validating get in touch header.");
        contactUs.fillForm("Jill Peterson", "jill@email.com", 
        "product sizes", "I can't find a size that fits me.");
        String uploadFilePath = "src\\main\\resources\\TestDocument.txt";
        contactUs.uploadFile(uploadFilePath);
        contactUs.submitFormAndAcceptAlert();
        softAssert.assertAll();
    }

    @Test 
    public void submitFormWithNoEmail() {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        boolean isHomePagePresent = homePage.isHomePageDisplayed();
        softAssert.assertTrue(isHomePagePresent, "Validating home page is present.");
        ContactUs contactUs = homePage.clickContactUsLink();
        String contactUsHeader = contactUs.getContactUsHeaderText();
        softAssert.assertEquals(contactUsHeader, "CONTACT US", "Valiadting contuct us header.");
        String contactUsGetInTouchHeader = contactUs.getGetInTouchHeaderText();
        softAssert.assertEquals(contactUsGetInTouchHeader, "GET IN TOUCH", 
            "Validating get in touch header.");
        contactUs.clickSubmitButton();
        String emailEmptyMessage = contactUs.getInvalidOrEmptyEmailMessage();
        softAssert.assertEquals(emailEmptyMessage, "Please fill out this field.", 
            "Validating empty email message."
        );
        softAssert.assertAll();
    }

    @Test 
    public void submitFormWithEmailWithNoAtSymbol() {
        SoftAssert softAssert = new SoftAssert();
        launchApplication();
        boolean isHomePagePresent = homePage.isHomePageDisplayed();
        softAssert.assertTrue(isHomePagePresent, "Validating home page is present.");
        ContactUs contactUs = homePage.clickContactUsLink();
        String contactUsHeader = contactUs.getContactUsHeaderText();
        softAssert.assertEquals(contactUsHeader, "CONTACT US", "Valiadting contuct us header.");
        String contactUsGetInTouchHeader = contactUs.getGetInTouchHeaderText();
        softAssert.assertEquals(contactUsGetInTouchHeader, "GET IN TOUCH", 
            "Validating get in touch header."
        );
        String email = "email";
        contactUs.enterEmail(email);
        contactUs.clickSubmitButton();
        String emailWithNoAtSymbolMessage = contactUs.getInvalidOrEmptyEmailMessage();
        softAssert.assertEquals(emailWithNoAtSymbolMessage, 
            "Please include an '@' in the email address. '" + email 
            + "' is missing an '@'.", 
            "Validating email with no '@' symbol message."
        );
        softAssert.assertAll();
    }

}
