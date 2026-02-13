package saucedemo.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class CheckoutPage {
    AndroidDriver driver;
    By firstName = AppiumBy.accessibilityId("test-First Name");
    By lastName = AppiumBy.accessibilityId("test-Last Name");
    By zipCode = AppiumBy.accessibilityId("test-Zip/Postal Code");
    By buttonContinue = AppiumBy.accessibilityId("test-CONTINUE");
    By buttonFinish = AppiumBy.accessibilityId("test-FINISH");
    By completeText = AppiumBy.androidUIAutomator("new UiSelector().text(\"THANK YOU FOR YOU ORDER\")");






    public CheckoutPage(AndroidDriver driver) {
        this.driver = driver;
    }
    public void fillShippingInfo(String fName, String lName, String zip) {
        driver.findElement(firstName).sendKeys(fName);
        driver.findElement(lastName).sendKeys(lName);
        driver.findElement(zipCode).sendKeys(zip);
    }
    public void clickContinue() {
        driver.findElement(buttonContinue).click();
    }
    public void clickFinish() {
        // Perintah: "Scroll ke bawah sampai nemu elemen yang punya description 'test-CHECKOUT', lalu klik."
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"test-FINISH\"));";
        driver.findElement(AppiumBy.androidUIAutomator(scrollCommand)).click();
    }
    public boolean isOrderSuccess() {
        return driver.findElement(completeText).isDisplayed();
    }

}
