package Elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.ReusableMethods;

public class ConfirmationElement extends ReusableMethods {
	WebDriver driver;
	public ConfirmationElement(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
@FindBy(css=".hero-primary")
public  WebElement confirmationMessage;



	
	

}
