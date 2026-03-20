package testScript;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilities.ScreenShotUtility;
import utilities.WaitUtility;

public class Base {

	public Properties properties;
	public FileInputStream fileInputStream;
	
	public WebDriver driver;
	/*public static ThreadLocal<WebDriver>driver=new ThreadLocal<>() ;
	public WebDriver getDriver() {
		return driver.get();
	}*/
	
	@BeforeMethod(alwaysRun = true)
	@Parameters("browser")
	public void browser_launch(String browser) throws Exception {
		try {
			properties=new Properties();
			fileInputStream=new FileInputStream(Constant.CONFIGFILE);
			properties.load(fileInputStream);
		}
		catch(Exception e){
		System.out.println(e);
		}
		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			throw new Exception("Invalid Browser");
		}
		//driver.get("https://groceryapp.uniqassosiates.com/admin");
		driver.get(properties.getProperty("url"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(WaitUtility.IMPLICITWAIT));
		driver.manage().window().maximize();
	}

	// Why getScreenshot call in after method:because last run is after method,if
	// any one fails we get screenshot
	@AfterMethod(alwaysRun = true)
	public void browserQuitAndClose(ITestResult iTestResult) throws IOException {
		if (iTestResult.getStatus() == iTestResult.FAILURE) {
			ScreenShotUtility screenshot = new ScreenShotUtility();
			screenshot.getScreenshot(driver, iTestResult.getName());// iTestResult-interface,name of failed testcase
		}

		driver.quit();
	}

}
