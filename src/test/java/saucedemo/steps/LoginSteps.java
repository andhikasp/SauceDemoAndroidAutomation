package saucedemo.steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import saucedemo.pages.LoginPage;

public class LoginSteps {
    LoginPage loginPage;

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage = new LoginPage(Hooks.driver);
        System.out.println("Aplikasi terbuka dan Page Object sudah siap!");

        }
    @When("I login with username {string} and password {string}")
    public void iLoginWithUsernameAndPassword(String username, String password) {
        loginPage.typeUsername(username);
        loginPage.typePassword(password);
    }
    @And("I click login")
    public void iClickLogin() {
        loginPage.clickLoginButton();
    }
    @Then("I success login")
    public void iSuccessLogin() { // HAPUS parameter String di sini!
        String actualMessage = loginPage.assertSuccessLoginMessage();
        Assert.assertTrue("Teks tidak cocok! Dapatnya: " + actualMessage,
                actualMessage.contains("PRODUCTS"));
    }












}
