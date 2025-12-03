package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import page.AddCustomerPage;
import page.ListCustomerPage;
import page.LoginPage;
import util.BrowserFactory;
import util.ExcelReader;

public class ListCustomerTest {

	WebDriver driver;

	ExcelReader exlReader = new ExcelReader("TestData\\POM Test data.xlsx");
	String userName = exlReader.getCellData("Login", "UserName", 2);
	String password = exlReader.getCellData("Login", "Password", 2);

	@Test
	public void validateListCustomerPage() {
		driver = BrowserFactory.init();
		LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
		loginPage.enterUserName(userName);
		loginPage.enterPassword(password);
		loginPage.clickLoginButton();
		AddCustomerPage addCustomerPage = PageFactory.initElements(driver, AddCustomerPage.class);
		addCustomerPage.clickOnCustomerButton();
		ListCustomerPage listCustomerPage = PageFactory.initElements(driver, ListCustomerPage.class);
		listCustomerPage.clickOnListCustomerButton();
		listCustomerPage.validateAndDeleteInsertedName();
		
		BrowserFactory.tearDown();
	}

}