package Elements;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Reusable.ReusableMethods;

public class LoginElements extends ReusableMethods{
		protected WebDriver driver;
		
		public LoginElements(WebDriver driver) { //constructor
			super(driver);
			this.driver = driver;
			PageFactory.initElements(driver, this); //know from where id is coming from
		}
		
			//Page Factory
		    @FindBy(id="userEmail")
			protected WebElement Email;
			//driver.findElement(By.id("userEmail"));
			
			@FindBy(id = "userPassword") 
			protected WebElement Pass;
			//driver.findElement(By.id("userPassword"));
			
			@FindBy(id="login")
			protected WebElement LoginBtn;
			//driver.findElement(By.id("login"));
			
			@FindBy(css="[class*='flyInOut']")
			protected WebElement LoginErrorMsg;
			

			
		
	}

