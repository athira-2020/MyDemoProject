package testScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;
import utilities.ExcelUtility;

public class LoginTest extends Base {

	@Test(priority = 1, groups = {
			"regression" }, retryAnalyzer = retry.Retry.class, description = "Login with valid username and password")
	public void verifyTheUserIsAbleToLoginWithValidCredentials() throws IOException {
		// String username="admin";
		// String password="admin";
		String username = ExcelUtility.getStringData(1, 0, "loginpage");
		String password = ExcelUtility.getStringData(1, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInButton();
		boolean homepage = loginpage.isDashboardDisplayed();
		Assert.assertTrue(homepage);// if homepage is true : asserttrue(true)-testcase pass,
									// asserttrue(false)-testcase fail

	}

	@Test(priority = 2, groups = { "regression" }, description = "Login with valid username and invalid password")
	public void verifyTheUserIsAbleToLoginWithValidUsernameInvalidPassword() throws IOException {
		// String username="admin";
		// String password="admin23";
		String username = ExcelUtility.getStringData(2, 0, "loginpage");
		String password = ExcelUtility.getStringData(2, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInButton();
		boolean alertmessage = loginpage.isErrorMessageDisplayed();
		Assert.assertTrue(alertmessage);
	}

	@Test(priority = 3, description = "Login with invalid username and valid password")
	public void verifyTheUserIsAbleToLoginWithInvalidUsernameValidPassword() throws IOException {
		// String username="admin23";
		// String password="admin";
		String username = ExcelUtility.getStringData(3, 0, "loginpage");
		String password = ExcelUtility.getStringData(3, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInButton();
		boolean alertmessage = loginpage.isErrorMessageDisplayed();
		Assert.assertTrue(alertmessage);
	}

	@Test(priority = 4, description = "Login with invalid username and invalid password")
	public void verifyTheUserIsAbleToLoginWithInvalidUsernameInvalidPassword() throws IOException {
		// String username="admin23";
		// String password="admin23";
		String username = ExcelUtility.getStringData(4, 0, "loginpage");
		String password = ExcelUtility.getStringData(4, 1, "loginpage");
		LoginPage loginpage = new LoginPage(driver);
		loginpage.enterTheUsername(username);
		loginpage.enterThePassword(password);
		loginpage.clickOnSignInButton();
		boolean alertmessage = loginpage.isErrorMessageDisplayed();
		Assert.assertTrue(alertmessage);
	}

}
