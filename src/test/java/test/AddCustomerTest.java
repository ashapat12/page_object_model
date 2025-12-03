package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import page.AddCustomerPage;
import page.DashboardPage;
import page.LoginPage;
import util.BrowserFactory;
import util.ExcelReader;

public class AddCustomerTest {
	
	WebDriver driver;
	
	ExcelReader exlReader = new ExcelReader("TestData\\POM Test data.xlsx");
	String userName = exlReader.getCellData("Login", "UserName", 2);
	String password = exlReader.getCellData("Login", "Password", 2);
	String expectedDashBoardText = exlReader.getCellData("Dashboard", "ExpectedDashboardText", 2);
	String addContactValidationText = exlReader.getCellData("AddCustomer", "AddContactValidationText", 2);
	String fullName = exlReader.getCellData("AddCustomer", "FullName", 2);
	String email = exlReader.getCellData("AddCustomer", "Email", 2);
	String phoneNumber = exlReader.getCellData("AddCustomer", "PhoneNumber", 2);
	String country = exlReader.getCellData("AddCustomer", "Country", 2);
	
	@Test
	public void userShouldBeAbleToAddCustomer() {
		driver = BrowserFactory.init();
		
		LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
		loginPage.enterUserName(userName);
		loginPage.enterPassword(password);
		loginPage.clickLoginButton();
		
		DashboardPage dashboardPage = PageFactory.initElements(driver, DashboardPage.class);
		Assert.assertEquals(dashboardPage.validateDashboardPageText(), expectedDashBoardText, "Dashboard page not found");
		
		AddCustomerPage addCustomerPage = PageFactory.initElements(driver, AddCustomerPage.class);
		addCustomerPage.clickOnCustomerButton();
		addCustomerPage.clickOnAddCustomerButton();
		Assert.assertEquals(addCustomerPage.getAddCustomerPageText(), addContactValidationText);
		addCustomerPage.enterFullName(fullName);
		addCustomerPage.enterName(email);
		addCustomerPage.enterPhoneNumber(phoneNumber);
		addCustomerPage.selectCountry(country);
		addCustomerPage.clickOnSaveButton();
		
		BrowserFactory.tearDown();
		
		
		
		
		
		

	}
	
}
