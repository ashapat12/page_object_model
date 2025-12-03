package page;

import org.apache.commons.math3.analysis.integration.gauss.BaseRuleFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import util.BrowserFactory;

public class AddCustomerPage extends BasePage {

	WebDriver driver;
	
	@FindBy (how = How.XPATH, using="//span[text()='Customers']") WebElement customerElement;
	@FindBy (how = How.XPATH, using="//span[text()='Add Customer']") WebElement addCustomerElement;
	@FindBy(how = How.XPATH, using = "//strong[text()= 'New Customer']") WebElement addCustomerHeaderTextElement;
	@FindBy (how = How.XPATH, using="//input[@name='name']") WebElement fullNameElement;
	@FindBy (how = How.XPATH, using="//input[@name='email']") WebElement emailElement;
	@FindBy (how = How.XPATH, using="//input[@id='phone']")WebElement phoneNumberElement;
	@FindBy (how = How.XPATH, using="//select[@name='country']") WebElement countryDropDownElement;
	@FindBy (how = How.XPATH, using="//button[@id = 'save_btn']") WebElement saveElement;
	
	public AddCustomerPage(WebDriver driver) {
		this.driver = driver;
	}
	
	public String getAddCustomerPageText() {
		String actualAddCustomerHeaderText = addCustomerHeaderTextElement.getText();
		return actualAddCustomerHeaderText;
	}
	
	public void clickOnCustomerButton() {
		customerElement.click();
	}
	
	public void clickOnAddCustomerButton() {
		addCustomerElement.click();
		
	}
	
	String insertedName;
	public void enterFullName(String fullName) {
		String insertedName = fullName + generateRandomNumber();
		fullNameElement.sendKeys(insertedName);
	}
	
	public void enterName (String email) {
		emailElement.sendKeys(email);
	}
		
	public void enterPhoneNumber(String phoneNumber) {
		phoneNumberElement.sendKeys(phoneNumber);
	}
	
	public void selectCountry(String dropDownOption) {
		selectFromDropDown(countryDropDownElement, dropDownOption );
		
	}
		
	public void clickOnSaveButton() {
		saveElement.click();
	}
		

}
