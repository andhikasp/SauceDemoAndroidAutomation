package saucedemo.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import saucedemo.pages.CartPage;
import saucedemo.pages.ProductPage;
import saucedemo.pages.CheckoutPage;
import saucedemo.pages.LoginPage;


public class PurchaseSteps {
//    LoginPage loginPage;
    ProductPage productPage = new ProductPage(Hooks.driver);
    CartPage cartPage = new CartPage(Hooks.driver);
    CheckoutPage checkoutPage = new CheckoutPage(Hooks.driver);

    @And("I add {string} to cart")
    public void iAddToCart(String itemName) {
        productPage.addItemToCart(itemName);
    }

    @And("I click the cart icon")
    public void iClickTheCartIcon() {
        productPage.clickCartButton();
    }
    @And("I click checkout button")
    public void iClickCheckoutButton() {
        cartPage.clickCheckout();
    }
    @And("I input first name {string}, last name {string} and zip code {string}")
    public void IInputFirstNameLastNameAndZipCode(String firstName, String lastName, String zipCode) {
        checkoutPage.fillShippingInfo(firstName, lastName, zipCode);
    }
    @And("I click continue button")
    public void iClickContinueButton() {
        checkoutPage.clickContinue();
    }
    @And("I click finish button")
        public void ClickFinishButton() {
        checkoutPage.clickFinish();
    }

    @Then("I should see text {string}")
    public void iShouldSeeText(String text) {
        boolean isSuccess= checkoutPage.isOrderSuccess();
        Assert.assertTrue(isSuccess);
    }




}
