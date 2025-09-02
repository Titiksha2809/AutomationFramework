package Elements;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.ReusableMethods;

public class CheckOutElement extends ReusableMethods{
	protected WebDriver driver;
	
	public CheckOutElement(WebDriver driver) { 
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); //know from where id is coming from
	}
	@FindBy(css=".totalRow button")
	protected WebElement checkOutBtn;
	
	@FindBy(css=".cartSection h3")
	protected List<WebElement> CartProducts;

	
	
	
	
	
	

}
