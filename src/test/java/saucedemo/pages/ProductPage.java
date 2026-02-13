package saucedemo.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;

public class ProductPage {
    AndroidDriver driver;
    By IconCart = AppiumBy.accessibilityId("test-Cart");

    public ProductPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void addBackpack() {
        // Karena Backpack biasanya paling atas, langsung klik aja text-nya
        driver.findElement(AppiumBy.xpath("//android.widget.TextView[@text='Sauce Labs Backpack']/parent::android.view.ViewGroup//android.view.ViewGroup[@content-desc='test-ADD TO CART']")).click();
    }

    public void addItemToCart(String productName) {
        // Scroll sampai nemu nama produk
        String scrollCommand = "new UiScrollable(new UiSelector().scrollable(true)).scrollIntoView(new UiSelector().text(\"" + productName + "\"));";
        driver.findElement(AppiumBy.androidUIAutomator(scrollCommand));

        // Klik Add to cart temannya si produk
        String xpath = "//android.widget.TextView[@text='" + productName + "']" +
                "/parent::android.view.ViewGroup" +
                "/parent::android.view.ViewGroup" +
                "//android.view.ViewGroup[@content-desc='test-ADD TO CART']";
        driver.findElement(By.xpath(xpath)).click();
    }

    public void clickCartButton() {
        driver.findElement(IconCart).click();
    }

}
