//package Actions;
//
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//
//import Elements.RegisterElements;
//
//public class RegisterActions extends RegisterElements{
//	 public RegisterActions(WebDriver driver) {
//	        super(driver); // Call parent constructor
//	    }
//	 
//	 public void InitalRegisterClick() {
//		 FirstRegister.click();
//	 }
//	 public void InitialLoginClick() {
//		 FirstLogin.click();
//	 }
//
//	    public void RegisterDetails(String FirstName, String LastName, String Email, String MobileNo, String Pass, String Cpass) {
//	    	Fname.sendKeys(FirstName); 
//	    	Lname.sendKeys(LastName);
//	    	userEmail.sendKeys(Email);
//	    	userMobile.sendKeys(MobileNo);
//	    	userPassword.sendKeys(Pass);
//	    	confirmPassword.sendKeys(Cpass);
//	    	CheckBox.click();
//	       ((JavascriptExecutor) driver).executeScript("arguments[0].click();", registerBtn);
//	       
//
//	    }
//
//}
//
