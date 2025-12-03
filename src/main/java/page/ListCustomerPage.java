package page;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByXPath;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

public class ListCustomerPage {

	WebDriver driver;
	
	@FindBy (how = How.XPATH, using="//span[text()='List Customers']")WebElement ListCustomerElement;
	
	public ListCustomerPage(WebDriver driver) {
		this.driver = driver ;
	}
	
	public void clickOnListCustomerButton() {
		ListCustomerElement.click();
	}
	
	public void validateAndDeleteInsertedName() {
		String beforeXPath = "//tbody/tr[";
		String afterXPath = "]/td[2]/a";
		//tbody/tr[1]/td[9]/button
		String xPathDelete = "1]/td[9]/button";
		for (int i=1; i<=5; i++) {
			String actualName = driver.findElement(By.xpath(beforeXPath+i+afterXPath)).getText();
			System.out.println(actualName);
			//AddCustomerPage  addCustomerPage = new AddCustomerPage(driver);
			if(actualName.contains(actualName)) {
				System.out.println("Inserted name exist");
				driver.findElement(By.xpath(beforeXPath + i + xPathDelete)).click();
				driver.findElement(By.xpath("//a[@id='yesBtn']")).click();
			}break;
		}

	}

}
