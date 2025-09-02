package Actions;

import org.openqa.selenium.WebDriver;

import Elements.OrderElement;

public class OrderActions extends OrderElement{
	public OrderActions(WebDriver driver) {
        super(driver); // Call parent constructor
    }
	
	 public Boolean VerifyProductDisplay(String ProductName) {
		  Boolean match = OrderedProducts.stream().anyMatch(product -> product.getText().equalsIgnoreCase(ProductName));
		  return match;
	  }

}
