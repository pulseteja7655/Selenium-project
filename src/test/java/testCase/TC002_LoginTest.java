package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

    @Test(groups={"Sanity","Master"})
    public void verify_login() {
        logger.info("****** Starting TC_002_LoginTest *****");
        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();
        
            LoginPage lp = new LoginPage(driver);
            
            // Use the email created in TC001 if available, otherwise use properties file
            String loginEmail = (registeredEmail != null) ? registeredEmail : p.getProperty("email");
            lp.setEmail(loginEmail);
            lp.setPassword(p.getProperty("password"));
            lp.clickLogin();
            
            MyAccountPage macc = new MyAccountPage(driver);
            boolean status = macc.isMyAccountPageExists();
            
            Assert.assertTrue(status, "Login failed: My Account page not visible.");
        } catch (Exception e) {
            Assert.fail("Test encountered an exception: " + e.getMessage());
        }
        logger.info("****** Finished TC_002_LoginTest *****");
    }
}