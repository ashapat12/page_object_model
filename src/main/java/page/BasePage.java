package page;

import java.util.Random;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

//BasePage can contain all common methods like RandomNumber, getText, selectFromDropDown, waitForElement
//Other pages can extends to BasePage.
public class BasePage {

	WebDriver driver;

	public String getMessageAlert(WebDriver driver) {
		String alertMessage = driver.switchTo().alert().getText();
		driver.switchTo().alert().accept();
		return alertMessage;
	}
	
	public void selectFromDropDown(WebElement element, String visibletext) {
		Select select = new Select(element);
		select.selectByVisibleText(visibletext);
	}
	
	public int generateRandomNumber() {
		Random random = new Random();
		int generatedNumber = random.nextInt(999);
		return generatedNumber;
		
	}
}