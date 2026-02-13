package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountPage extends BasePageV121{
	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	

	@FindBy(xpath="//div[@class='list-group']//a[normalize-space()=\"Logout\"]")
	WebElement lnkLogout;
	
	@FindBy(xpath="//h2[normalize-space()='My Account']")
	WebElement msgHeading;

	public boolean isMyAccountPageExists()
	{
		try {
		return (msgHeading.isDisplayed());
		}
		catch(Exception e)
		{
			return false;
		}
	}
	
	public void cliclLogout()
	{
		lnkLogout.click();
	}
	
}
