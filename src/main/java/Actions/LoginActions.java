package Actions;
import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import Elements.LoginElements;

public class LoginActions extends LoginElements {
    public LoginActions(WebDriver driver) {
        super(driver); // Call parent constructor
    }

    public ProductCatlougeActions LoginDetails(String email, String password) {
        Email.sendKeys(email); //Email form parent class
        Pass.sendKeys(password);
        LoginBtn.click();
        ProductCatlougeActions products = new ProductCatlougeActions(driver);
        return products;

    }
    
    public String getloginErrorMsg() {
    	waitForElementToAppear(LoginErrorMsg);
    	return LoginErrorMsg.getText();    	
    }
    
 
	public void GoTo() {
    	driver.get("https://rahulshettyacademy.com/client/#/auth/login/");
    }
	
}