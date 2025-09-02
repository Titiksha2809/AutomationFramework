package AutomationFramework.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import Actions.LoginActions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseTest {
	public static WebDriver driver;
	public static LoginActions login;

	public static WebDriver initializeDriver() throws IOException {
		Properties prop = new Properties();
		FileInputStream file = new FileInputStream(
				"C:/Users/Titiksha.sharma/eclipse-workspace/AutomationFramework/src/main/java/TestData/Data.properties");
		prop.load(file);
		String BrowserName = prop.getProperty("browser").trim();

		if (BrowserName.contains("chrome")) {
			ChromeOptions options = new ChromeOptions();
			WebDriverManager.chromedriver().setup();
			if (BrowserName.contains("headless")) {
				options.addArguments("headless");
			}
			driver = new ChromeDriver();
			//driver.manage().window().setSize(new Dimension(1440,900)); //run in full screen
		}

		else if (BrowserName.equalsIgnoreCase("edge")) {
			System.setProperty("webdriver.edge.driver", "edge.exe");
			driver = new EdgeDriver();
		} else {
			throw new RuntimeException("Invalid browser name in Data.properties: " + BrowserName);
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;

	}

	@BeforeMethod(alwaysRun = true)
	public static LoginActions launchApplication() throws IOException {
		driver = initializeDriver();
		login = new LoginActions(driver);
		login.GoTo();
		return login;
	}

	@AfterMethod(alwaysRun = true)
	public void closeWindow() {
		driver.close();

	}

	public List<HashMap<String, String>> getJsonDataToMap(String fileName) throws IOException {
		// json to string
		String jsonContent = FileUtils.readFileToString(new File(fileName), StandardCharsets.UTF_8);
		// string to hashmap
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent,
				new TypeReference<List<HashMap<String, String>>>() {
				});
		return data;
	}

	public String getScreenShot(String testcaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File file = new File(System.getProperty("user.dir") + "//reports//" + testcaseName + ".png");
		File source = ts.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testcaseName + ".png";

	}

}
