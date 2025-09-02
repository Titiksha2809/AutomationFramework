package AutomationFramework.AutomationFramework;

import Actions.CheckOutActions;
import Actions.ConfirmationAction;
import Actions.LoginActions;
import Actions.OrderActions;
import Actions.PaymentActions;
import Actions.ProductCatlougeActions;
import AutomationFramework.TestComponents.BaseTest;
import Reusable.ReusableMethods;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import TestData.DataReader;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


public class StandAloneTest extends BaseTest {
	@Test(dataProvider = "getData")
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {
		String Country = "India";
		// RegisterActions register = new RegisterActions(driver);
//        register.InitalRegisterClick();
//        register.RegisterDetails("John", "Doe", "john@test4.com", "9876543210", "Password@123", "Password@123");
//        register.InitialLoginClick();

		ProductCatlougeActions products = login.LoginDetails(input.get("email"), input.get("Password"));

		List<WebElement> productList = products.getProductList();
		productList.stream().map(product -> product.findElement(By.tagName("h5")).getText())
				.forEach(System.out::println);
		products.addProductToCartBtn(input.get("ProductName"));
		CheckOutActions CheckOut = products.AddCartHeader();

		Boolean match = CheckOut.VerifyProductDisplay(input.get("ProductName"));
		Assert.assertTrue(match);

		PaymentActions payment = CheckOut.goToCheckOut();

		payment.selectCountry(Country);
		ConfirmationAction confirmMsg = payment.submitOrder();

		String ConfirmMessage = confirmMsg.getConfirmationMessage();
		Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("Thankyou for the order."));

	}

	@Test(dataProvider = "getData",dependsOnMethods = { "submitOrder" })
	public void OrderHistory(HashMap<String, String> input)
			throws IOException, InterruptedException {
		ProductCatlougeActions products = login.LoginDetails(input.get("email"), input.get("Password"));
		OrderActions orderPage = products.OrderHeader();
		Assert.assertTrue(orderPage.VerifyProductDisplay(input.get("ProductName")));
	}

	@DataProvider
	public Object[][] getData() throws IOException {
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "john@test4.com");
//		map.put("Password", "Password@123");
//		map.put("ProductName", "ZARA COAT 3");
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "john@test4.com");
//		map1.put("Password", "Password@123");
//		map1.put("ProductName", "ADIDAS ORIGINAL");
//		return new Object[][] { { map }, { map1 } };

		List<HashMap<String, String>> data = getJsonDataToMap(
				"C:\\Users\\Titiksha.sharma\\eclipse-workspace\\AutomationFramework\\src\\main\\java\\TestData\\PurchaseFlow.json");
		return new Object[][] { { data.get(0) }, { data.get(1) } };

	}

}