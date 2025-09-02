package Actions;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

import Elements.CheckOutElement;

public class CheckOutActions extends CheckOutElement {
	public CheckOutActions(WebDriver driver) {
        super(driver); // Call parent constructor
    }
  public Boolean VerifyProductDisplay(String ProductName) {
	  Boolean match = CartProducts.stream().anyMatch(product -> product.getText().equalsIgnoreCase(ProductName));
	  return match;
  }
 
  
  public PaymentActions goToCheckOut() throws InterruptedException  {
	  waitForOverlayToDisappear();
	  ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
	  waitForElementToBeClickable(checkOutBtn);
	  checkOutBtn.click();
	   
	   PaymentActions payment = new PaymentActions(driver);
       return payment;
  } 
  
}
