package testScript;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.HomePage;
import utilities.ExcelUtility;

public class HomeTest extends Base {
	@Test(priority = 1, description = "Login and Logout")
	public void verifyTheUserIsAbleToLoginWithValidCredentialsAndLogout() throws IOException {
		String username = ExcelUtility.getStringData(1, 0, "loginpage");
		String password = ExcelUtility.getStringData(1, 1, "loginpage");

		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInButton();

		HomePage logoutpage = new HomePage(driver);
		logoutpage.clickAdmin();
		logoutpage.clickLogout();
		//add assertion to display login button
	}

}
