package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePageV121;
import PageObjects.LoginPageV121;
import PageObjects.MyAccountPage;
import TestBase.BaseClass;

public class TC001_LoginPageTestV121 extends BaseClass{
	
	@Test()
	public void VerifyLogin()
	{
		logg.info("***** Starting TC001_LoginPageTestV121 *****");
		
		try {
		//HomePage
		HomePageV121 hp = new HomePageV121(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		
		//LoginPage
		LoginPageV121 lp = new LoginPageV121(driver);
		lp.setEmailAddress(p.getProperty("email"));
		lp.setPassword(p.getProperty("pwd"));
		lp.LoinBtn();
		
		//MyAccountPage
		MyAccountPage mp = new MyAccountPage(driver);
		boolean targetPage = mp.isMyAccountPageExists();
		
		Assert.assertTrue(targetPage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		logg.info("***** Finished TC001_LoginPageTestV121 *****");
		
	}

	
}
