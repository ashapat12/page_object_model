 package page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.testng.Assert;

public class DashboardPage {
	
	WebDriver driver;
	
	//Element attributes
	@FindBy (how = How.XPATH, using="//strong[text()='Dashboard']") WebElement dashBoardHeaderElement;
	
	public DashboardPage(WebDriver driver) {
		this.driver =driver;
	}
	
	public String validateDashboardPageText() {
		String dashboardHeaderText = dashBoardHeaderElement.getText();
		return dashboardHeaderText;
		
	}
}
