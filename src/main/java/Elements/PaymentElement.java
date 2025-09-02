package Elements;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Actions.ConfirmationAction;
import Reusable.ReusableMethods;

public class PaymentElement extends ReusableMethods{
	
	public PaymentElement(WebDriver driver) { 
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this); //know from where id is coming from
	}
	
	@FindBy(css="[placeholder='Select Country']")
	protected WebElement country;
	
	@FindBy(xpath = "(//button[contains(@class,'ta-item')])[2]")
	protected WebElement IndiaCountry;

	protected By results = By.cssSelector(".ta-results");
	
	@FindBy(css=".action__submit")
	protected WebElement submit;
    

}
