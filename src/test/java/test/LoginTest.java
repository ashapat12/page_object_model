package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;
import org.testng.annotations.Test;

import page.LoginPage;
import util.BrowserFactory;
import util.ExcelReader;

public class LoginTest {

	WebDriver driver;
	
	//test data
	//Data will come from Excel. Create new folder call TestData/MockData and paste the Excel file.
	//Or can create package TestData package in src/main/java and paste the file.
	ExcelReader readExl = new ExcelReader("TestData\\POM Test data.xlsx");
	String userName = readExl.getCellData("Login", "UserName", 2);
	String password = readExl.getCellData("Login", "Password", 2);
	String expectedHeaderText = readExl.getCellData("Dashboard", "ExpectedDashboardText", 2);
	String expectedUsernameAlertText = readExl.getCellData("Login", "UserALertTextMessage", 2);
	String expectedPasswordAlertText = readExl.getCellData("Login", "UserPasswordTextMessage", 2);


	@Test
	public void validUserShouldBeABleToLogin() {
		driver = BrowserFactory.init();
		
		//create loginPage object using PageFactory to transfer the webDriver but create parameterized constructor in LoginPage
		//to evoke the constructor.
		LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
		loginPage.enterUserName(userName);
		loginPage.enterPassword(password);
		loginPage.clickLoginButton();
		
		BrowserFactory.tearDown();
	}
	
	@Test
	public void validateAlertMessage() {
		driver = BrowserFactory.init();
		LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
		loginPage.clickLoginButton();
		Assert.assertEquals(loginPage.getUsernameAlertMsg(), expectedUsernameAlertText);
		
		loginPage.enterUserName(userName);
		loginPage.clickLoginButton();
		String actualPasswordAlertMessage = loginPage.getPasswordAlertMsg();
		System.out.println("password message:"+actualPasswordAlertMessage);
		Assert.assertEquals(actualPasswordAlertMessage, expectedPasswordAlertText);
		
		BrowserFactory.tearDown();
	}
	
	@Test
	public void validatePasswordAlertMessage() {
		driver = BrowserFactory.init();
		
		LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
		loginPage.enterUserName(userName);
		loginPage.clickLoginButton();
		String actualPasswordAlertMessage = loginPage.getPasswordAlertMsg();
		System.out.println("password message:"+actualPasswordAlertMessage);
		Assert.assertEquals(actualPasswordAlertMessage, expectedPasswordAlertText);
		
		BrowserFactory.tearDown();
	}


}
