package AutomationFramework.StepDefination;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;

import Actions.CheckOutActions;
import Actions.ConfirmationAction;
import Actions.LoginActions;
import Actions.PaymentActions;
import Actions.ProductCatlougeActions;
import AutomationFramework.TestComponents.BaseTest;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinations extends BaseTest {
    public LoginActions login;
    public ProductCatlougeActions products;
    public ConfirmationAction confirmMsg;

    @Given("I landed on home page")
    public void I_landed_on_home_page() throws IOException {
        login = launchApplication();
    }

    @Given("Logged in with username {string} and password {string}")
    public void userLoginCredentials(String username, String password) {
        products = login.LoginDetails(username, password);
    }

    @When("^I add the product (.+) to cart$")
    public void AddProductToCart(String ProductName) {
        List<WebElement> productList = products.getProductList();
        products.addProductToCartBtn(ProductName);
    }

    @And("^Checkout (.+) and submit the order$")
    public void CheckOutAndSubmitOrder(String ProductName) throws InterruptedException {
        CheckOutActions CheckOut = products.AddCartHeader();

        Boolean match = CheckOut.VerifyProductDisplay(ProductName);
        Assert.assertTrue(match);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");        
        PaymentActions payment = CheckOut.goToCheckOut();
        js.executeScript("window.scrollTo(0, document.body.scrollHeight);");        
        payment.selectCountry("India");
        confirmMsg = payment.submitOrder();
    }

    @Then("{string} message is displayed on ConfirmationPage")
    public void MessageDisplayedOnConfirmationPage(String expectedMessage) {
        String ConfirmMessage = confirmMsg.getConfirmationMessage();
        Assert.assertTrue(ConfirmMessage.equalsIgnoreCase(expectedMessage));

        driver.close();
    }
    
    @Then ("{string} message is displayed")
    public void ErrorMessage(String expectedMessage) {
    	Assert.assertEquals("expectedMessage", login.getloginErrorMsg());
    	 driver.close();
    }
}
