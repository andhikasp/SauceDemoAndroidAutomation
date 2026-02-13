package saucedemo.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class LoginPage {
    AndroidDriver driver;
    By usernameField = AppiumBy.accessibilityId("test-Username");
    By passwordField = AppiumBy.accessibilityId("test-Password");
    By loginButton = AppiumBy.accessibilityId("test-Login");
    By AssertSuccessLogin = AppiumBy.androidUIAutomator("new UiSelector().text(\"PRODUCTS\")");

    public LoginPage(AndroidDriver driver) {this.driver = driver;}
    public void typeUsername(String username) {driver.findElement(usernameField).sendKeys(username);}
    public void typePassword(String password) {driver.findElement(passwordField).sendKeys(password);}
    public void clickLoginButton() {driver.findElement(loginButton).click();}
    public String assertSuccessLoginMessage() {
        try {
            return driver.findElement(AssertSuccessLogin).getText();
        } catch (Exception e) {
            return "";
        }
    }

}
