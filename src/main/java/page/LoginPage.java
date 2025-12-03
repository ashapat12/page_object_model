package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import util.BrowserFactory;

public class LoginPage extends BasePage{

	WebDriver driver;

	// Element attributes
	// In POM cannot store elements using by, use @FindBy
	@FindBy(how = How.XPATH, using = "//input[@id='user_name']")
	WebElement userNameElement;
	@FindBy(how = How.XPATH, using = "//input[@id='password']")
	WebElement PasswordElement;
	@FindBy(how = How.XPATH, using = "//button[@id='login_submit']")
	WebElement LoginElement;

	public LoginPage(WebDriver driver) {
		this.driver = driver; //this keyword will allows to build connections between driver in line 12 and line 24.
	}
	
	public void enterUserName(String userName) {
		userNameElement.sendKeys(userName);
	}
	
	public void enterPassword(String password) {
		PasswordElement.sendKeys(password);
	}
	
	public void clickLoginButton() {
		LoginElement.click();
	}
	public String getUsernameAlertMsg() {
		String actualUsernameNameAlertMsg = getMessageAlert(driver);
		return actualUsernameNameAlertMsg;
	}
	
	public String getPasswordAlertMsg() {
		
		String actualPasswordAlertMessage = getMessageAlert(driver);
		return actualPasswordAlertMessage;
	}
	
//	public String getMessageAlert() {
//		String alertMessage = driver.switchTo().alert().getText();
//		driver.switchTo().alert().accept();
//		return alertMessage;
//		
//	}

}
