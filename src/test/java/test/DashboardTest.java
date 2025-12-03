package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import page.DashboardPage;
import page.LoginPage;
import util.BrowserFactory;
import util.ExcelReader;

public class DashboardTest {

	WebDriver driver;

	ExcelReader exlReader = new ExcelReader("TestData\\POM Test data.xlsx");
	String userName = exlReader.getCellData("Login", "UserName", 2);
	String password = exlReader.getCellData("Login", "Password", 2);
	String expectedDashBoardText = exlReader.getCellData("Dashboard", "ExpectedDashboardText", 2);

	@Test
	public void validateDashboardPageText() {
		driver = BrowserFactory.init();
		
		LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
		loginPage.enterUserName(userName);
		loginPage.enterPassword(password);
		loginPage.clickLoginButton();
		DashboardPage dashboardPage = PageFactory.initElements(driver, DashboardPage.class);
		Assert.assertEquals(dashboardPage.validateDashboardPageText(), expectedDashBoardText, "Dashboard page not found");
		BrowserFactory.tearDown();

	}
}
