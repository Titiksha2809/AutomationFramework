package AutomationFramework.AutomationFramework;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

import Actions.CheckOutActions;
import Actions.ProductCatlougeActions;
import AutomationFramework.TestComponents.BaseTest;

public class ErrorValidations extends BaseTest {
	@Test(groups= {"ErrorHandling"})
	public void loginError() throws IOException {
	    login.LoginDetails("john@test4.com", "Password@1234");
		Assert.assertEquals("Incorrect email or password.", login.getloginErrorMsg());
	}
	
	
	@Test
	public void ProductError() throws IOException {
		String ProductName = "ZARA COAT 3";
		ProductCatlougeActions products = login.LoginDetails("john@test4.com", "Password@123");

		List<WebElement> productList = products.getProductList();
		products.addProductToCartBtn(ProductName);
		CheckOutActions CheckOut = products.AddCartHeader();

		Boolean match = CheckOut.VerifyProductDisplay("ZARA COAT 3");
		Assert.assertTrue(match);
	}
}
