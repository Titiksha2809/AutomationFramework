package Elements;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.ReusableMethods;

public class OrderElement extends ReusableMethods{

	public OrderElement(WebDriver driver) { 
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); //know from where id is coming from
	}
	@FindBy(css=".totalRow button")
	protected WebElement checkOutBtn;
	
	@FindBy(css="tr td:nth-child(3)")
	protected List<WebElement> OrderedProducts;
}
