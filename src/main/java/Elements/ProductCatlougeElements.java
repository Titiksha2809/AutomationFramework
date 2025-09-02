package Elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import Reusable.ReusableMethods;

public class ProductCatlougeElements extends ReusableMethods{
protected WebDriver driver;
	
	public ProductCatlougeElements(WebDriver driver) {
        super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); //know from where id is coming from
	}
	@FindBy(css=".mb-3")
	protected List<WebElement> products;
	
	protected By product = By.cssSelector(".mb-3");
	protected By addToCartBtn = By.cssSelector(".card-body button:last-of-type");
	protected By ToastMsg = By.cssSelector("#toast-container");

	
}
