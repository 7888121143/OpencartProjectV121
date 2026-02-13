package TestCases;

import static org.testng.Assert.assertEquals;

import java.nio.file.Watchable;
import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPageV121;
import PageObjects.HomePageV121;
import TestBase.BaseClass;

public class TC001_AccountRegistraionTestV121 extends BaseClass{

	@Test
	public void verify_AcoountRegistration()
	{
			logg.info("***** Starting TC001_AccountRegistraionTestV121 *****");
			
			try {
			
			HomePageV121 hp= new HomePageV121(driver);
			hp.clickMyAccount();
			logg.info("***** Clicked on MyAccount *****");
			hp.clickRegister();
			logg.info("***** Clicked on Register *****");
			
			
			AccountRegistrationPageV121 regpge = new AccountRegistrationPageV121(driver);
			logg.info("***** Providing Customer details *****");
			
			regpge.setFirstName(randomeString().toUpperCase());
			regpge.setLastName(randomeString().toUpperCase());
			regpge.setEmail(randomeString()+"@gmail.com");
			regpge.setTelephone(randomeNumber());
			
			String password= randomeAlphanumeric();
			
			regpge.setPassword(password);
			regpge.setConfirmPassword(password);
			
			regpge.setPrivacyPolicy();
			regpge.clickContinue();
			logg.info("***** Validating expected message *****");
			String confmsg = regpge.getConfirmationMsg();
			Assert.assertEquals(confmsg, "Your Account Has Been Created!");
			}
			catch(Exception e)
			{
				logg.error("Test Failed");
				logg.debug("debug logs..");
				Assert.fail();
			}
			logg.info("***** Finished TC001_AccountRegistraionTestV121 *****");
	}
	
	
	
	
}



























