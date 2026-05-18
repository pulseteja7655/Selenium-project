package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;
import Utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Regression")
	public void verify_loginDDT(String email, String pwd, String exp) throws InterruptedException
	{
		logger.info("***** starting TC_003_LoginDDT ******");
		
		try
		{
			HomePage hp = new HomePage(driver);
			hp.clickMyAccount();
			hp.clickLogin();
			
			LoginPage lp = new LoginPage(driver);
			lp.setEmail(email);
			lp.setPassword(pwd);
			lp.clickLogin();
				
			MyAccountPage macc = new MyAccountPage(driver);
			boolean targetPage = macc.isMyAccountPageExists();
			
			if(exp.equalsIgnoreCase("Valid"))
			{
				if(targetPage == true)
				{			
					macc.clickLogout();
					Assert.assertTrue(true);
				}
				else
				{
					logger.error("Login failed for valid credentials: " + email);
					Assert.assertTrue(false, "Login failed for valid data set.");
				}
			}
			
			if(exp.equalsIgnoreCase("Invalid"))
			{
				if(targetPage == true)
				{
					macc.clickLogout();
					logger.error("Login succeeded for invalid credentials: " + email);
					Assert.assertTrue(false, "Login succeeded unexpectedly for invalid data.");
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
			
		}
		catch(Exception e)
		{
			logger.error("DDT Test encountered an error: " + e.getMessage());
			Assert.fail("Test failed due to exception: " + e.getMessage());
		}
		
		Thread.sleep(2000);
		logger.info("***** Finished TC_003_LoginDDT ******");
	}
}