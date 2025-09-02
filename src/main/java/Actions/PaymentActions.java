package Actions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import Elements.PaymentElement;

public class PaymentActions extends PaymentElement{
	public PaymentActions(WebDriver driver) {
        super(driver); // Call parent constructor
    }
	
	 public void selectCountry(String CountryName) {
//		  Actions a = new Actions(driver);
//		  a.sendKeys(country,CountryName);
//		  waitForElementToAppear(results);
//		  IndiaCountry.click();
		    country.sendKeys(CountryName); 
		    waitForElementToAppear(results);
	        //((JavascriptExecutor) driver).executeScript("arguments[0].click();", IndiaCountry);
		    IndiaCountry.click();
	  }
	  
	  public ConfirmationAction submitOrder() {
		  waitForOverlayToDisappear();
		  System.out.println("BeforeScrolling");	  
		  ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", new Object[]{submit});
	     // ((JavascriptExecutor) driver).executeScript("arguments[0].click();", submit);
		  System.out.println("AfterScrollingScrolling");	  

		  waitForElementToBeClickable(submit);
		  submit.click();
		  
		  
		  ConfirmationAction confirmMsg = new ConfirmationAction(driver);
		  return confirmMsg;

	  }

}
