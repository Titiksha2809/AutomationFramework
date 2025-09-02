package Actions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import Elements.ConfirmationElement;

public class ConfirmationAction extends ConfirmationElement{
	WebDriver driver;
	public ConfirmationAction(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public String getConfirmationMessage() {
		return confirmationMessage.getText();
	}

}
