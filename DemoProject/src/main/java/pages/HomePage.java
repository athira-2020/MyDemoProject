package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
	public WebDriver driver;
	@FindBy(xpath = "//a[@data-toggle='dropdown']")
	WebElement admin;
	@FindBy(xpath = "//a[@class='dropdown-item' and contains(@href,'logout')]")
	WebElement logout;
	
	@FindBy(xpath = "//a[@class='small-box-footer' and contains(@href, 'list-news')]")
	WebElement manageNewsMoreInfoButton;

	public HomePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public ManageNewsPage clickManageNewsMoreInfoButton() {
		manageNewsMoreInfoButton.click();
		return new ManageNewsPage(driver);
	}
	
	
	public void clickLogout() {
		logout.click();
	}

	public void clickAdmin() {
		admin.click();
	}

}
