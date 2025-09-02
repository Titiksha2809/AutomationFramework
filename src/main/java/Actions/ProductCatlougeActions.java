package Actions;
import Elements.ProductCatlougeElements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductCatlougeActions extends ProductCatlougeElements{
	public ProductCatlougeActions(WebDriver driver) {
        super(driver); // Call parent constructor
    }
	
	
	public List<WebElement> getProductList() {
		waitForElementToAppear(product);
		return products;
	}
	
	public WebElement getProductByName(String productName) {
		WebElement prod =  getProductList().stream().filter(product-> 
		product.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null);
		return prod;
				
	}
	
	public void addProductToCartBtn(String productName) {
		WebElement prodAddToCartBtn = getProductByName(productName);
		prodAddToCartBtn.findElement(addToCartBtn).click();
		waitForElementToAppear(ToastMsg);		
			}

	

}
