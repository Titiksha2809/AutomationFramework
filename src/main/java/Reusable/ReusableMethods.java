package Reusable;

import java.time.Duration;
import Actions.CheckOutActions;
import Actions.OrderActions;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ReusableMethods {
	protected WebDriver driver;
	private WebDriverWait wait;

	public ReusableMethods(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this); // know from where id is coming from

	}

	@FindBy(css = "[routerlink*='cart']")
	WebElement cartHeader;
	
	@FindBy(css = "[routerlink*='myorders']")
	WebElement orderHeader;

	public void waitForElementToAppear(By findBy) {
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}

	public void waitForElementToAppear(WebElement element) {
		wait.until(ExpectedConditions.visibilityOf(element));
	}

	public void waitForElementToDisappear(WebElement ele) {
		wait.until(ExpectedConditions.invisibilityOf(ele));
	}

	public void waitForOverlayToDisappear() {
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
	}

	public void waitForElementToBeClickable(WebElement elementToClick) {
		wait.until(ExpectedConditions.elementToBeClickable(elementToClick));
	}

	public CheckOutActions AddCartHeader() {
		waitForOverlayToDisappear();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartHeader);
		cartHeader.click();
		CheckOutActions CheckOut = new CheckOutActions(driver);
		return CheckOut;

	}
	
	public OrderActions OrderHeader() {
		waitForOverlayToDisappear();
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", cartHeader);
		orderHeader.click();
		OrderActions Order = new OrderActions(driver);
		return Order;
	}
}
