package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	public WebDriver driver;
	// PageUtility pageutility=new PageUtility();
	@FindBy(xpath = "//input[@placeholder='Username']")
	WebElement usernamefield;
	@FindBy(xpath = "//input[@placeholder='Password']")
	WebElement passwordfield;
	@FindBy(xpath = "//button[@type='submit']")
	WebElement signInButton;
	@FindBy(xpath = "//p[text()='Dashboard']")
	WebElement dashboard;
	@FindBy(xpath = "//div[contains(@class, 'alert-danger')]")
	WebElement errormessage;

	@FindBy(xpath = "//button[@onclick='jsAlert()']")
	WebElement simplealert;
	@FindBy(xpath = "//span[text()='Draggable n°3']")
	WebElement drag;
	@FindBy(xpath = "//div[@id='mydropzone']")
	WebElement drop;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);// initElements-used to initailize webelements, driver-local
												// driver,this-current class instance driver
	}

	public LoginPage enterTheUsername(String username) {
		usernamefield.sendKeys(username);
		return this;
	}

	public LoginPage enterThePassword(String password) {
		passwordfield.sendKeys(password);
		return this;
	}

	/*
	 * public void dropdown() { //PageUtility pageutility=new PageUtility();
	 * pageutility.dropDownVisibleText(passwordfield, null); }
	 */

	public HomePage clickOnSignInButton() {
		signInButton.click();
		return new HomePage(driver);
	}

	public boolean isDashboardDisplayed() {
		return dashboard.isDisplayed();
	}

	public boolean isErrorMessageDisplayed() {
		return errormessage.isDisplayed();
	}

}
