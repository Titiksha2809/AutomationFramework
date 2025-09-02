//package Elements;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.support.FindBy;
//import org.openqa.selenium.support.PageFactory;
//
//@UserFlow 
//public class RegisterElements {
//	protected WebDriver driver;
//	
//	public RegisterElements(WebDriver driver) {
//		this.driver = driver;
//		PageFactory.initElements(driver, this); //know from where id is coming from
//	}
//	
//	@FindBy(xpath="//a[text()='Register']")
//	protected WebElement FirstRegister;
//	
//	@FindBy(xpath="//button[text()='Login']")
//	protected WebElement FirstLogin;
//	
//	@FindBy(id="firstName") //Page Factory
//	protected WebElement Fname;
//	
//	@FindBy(id="lastName") 
//	protected WebElement Lname;
//	
//	@FindBy(id="userEmail") 
//	protected WebElement userEmail;
//	
//	@FindBy(id="userMobile") 
//	protected WebElement userMobile;
//	
//	@FindBy(id="userPassword") 
//	protected WebElement userPassword;
//	
//	@FindBy(id="confirmPassword") 
//	protected WebElement confirmPassword;
//	
//	@FindBy(xpath="//input[@type='checkbox' and contains(@class, 'ng-untouched')]")
//	protected WebElement CheckBox;
//	
//	@FindBy(id = "login")
//	protected WebElement registerBtn;
//
//   
//
//}
