package testCases;

import org.testng.annotations.Test;
import org.testng.Assert;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {

    @Test(groups = { "Sanity", "Master" })
    public void verify_login() {
        logger.info("****** Starting TC_002_LoginTest *****");

        try {
            // HomePage
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            // Login
            LoginPage lp = new LoginPage(driver);
            lp.setEmail(p.getProperty("email"));
            lp.setPassword(p.getProperty("password"));
            lp.clickLogin();

            // MyAccount
            MyAccountPage macc = new MyAccountPage(driver);
            boolean targetPage = macc.isMyAccountPageExists();

            // Assertion
            Assert.assertTrue(targetPage); // Assert.assertEquals(targetPage, true,"Login failed");

        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
            Assert.fail();
        }

        logger.info("****** Finished TC_002_LoginTest *****");
    }

}
