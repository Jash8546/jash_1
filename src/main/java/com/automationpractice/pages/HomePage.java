package com.automationpractice.pages;

import com.automationpractice.utility.Utility;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

public class HomePage extends Utility {

    private static final Logger log = LogManager.getLogger(HomePage.class.getName());

    @CacheLookup
    @FindBy(xpath = "//p[text()='Consent']")
    WebElement acceptCookiesButton;


    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Signup / Login']")
    WebElement signup;

    @CacheLookup
    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement username;

    @CacheLookup
    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement emailAddress;

    @CacheLookup
    @FindBy(xpath = "//button[normalize-space()='Signup']")
    WebElement signupButton;

    @CacheLookup
    @FindBy(xpath = "//img[@alt='Website for automation practice']")
    WebElement homePage;

    @CacheLookup
    @FindBy(xpath = "//div[@class='features_items']//div[2]//div[1]//div[1]//div[2]")
    WebElement product;

    @CacheLookup
    @FindBy(linkText = "Add to cart")
    WebElement addToCartButton;

    @CacheLookup
    @FindBy(xpath = "//h4[normalize-space()='Added!']")
    WebElement verifyAdded;

    @CacheLookup
    @FindBy(xpath = "//u[normalize-space()='View Cart']")
    WebElement viewCart;



    public void mousehovertosignup() {
        mouseHoverToElement(signup);
    }

    public void clickonsignup() {
        clickOnElement(signup);
    }

    public void clicksOnUserNameField() {
        clickOnElement(username);
    }

    public void enterUsername(String user) {
        sendTextToElement(username, user);
    }

    public void clicksOnEmailField() {
        clickOnElement(emailAddress);
    }

    public void enteremail(String email) {
        sendTextToElement(emailAddress, email);
    }

    public void clickOnSignUpButton() {
        clickOnElement(signupButton);
    }

    public void acceptCookiesIfPresent() {
        try {
            if (acceptCookiesButton.isDisplayed()) {
                clickOnElement(acceptCookiesButton);
                log.info("✅ Cookies accepted successfully");
            }
        } catch (Exception e) {
            log.info("ℹ️ No cookie popup found — continuing without action");
        }
    }

    public String verifyHomePage() {
        return getTextFromElement(homePage);

    }

    public void mouseHoverToProduct() {
        mouseHoverToElement(product);
    }

    public void clickOnAddToCart() {
        clickOnElement(addToCartButton);
    }

    public String verifySuccessfullyAddedButton() {
        return getTextFromElement(verifyAdded);
    }

    public void clickOnViewCart(){
        clickOnElement(viewCart);
    }

}







