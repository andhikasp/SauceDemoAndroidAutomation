package saucedemo.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;


public class CartPage {
    AndroidDriver driver;
    By checkoutButton = AppiumBy.accessibilityId("test-CHECKOUT");

    public CartPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void clickCheckout() {
        // Perintah: "Scroll ke bawah sampai nemu elemen yang punya description 'test-CHECKOUT', lalu klik."
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().description(\"test-CHECKOUT\"));";
        driver.findElement(AppiumBy.androidUIAutomator(scrollCommand)).click();
    }
}
