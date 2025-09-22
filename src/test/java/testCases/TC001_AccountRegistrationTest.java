package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {

    @Test(groups = { "Regression", "Master" })
    public void verify_account_registration() {
        logger.info("Starting test case: verify_account_registration");

        try {
            // Initialize HomePage with driver
            HomePage hp = new HomePage(driver);

            // Perform actions
            hp.clickMyAccount();
            logger.info("Clicked on My account");

            hp.clickRegister();
            logger.info("Clicked on Register");

            AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
            logger.info("Providing customer details");

            // Fill registration form
            regpage.setFirstName(randomeString().toUpperCase());
            regpage.setLastName(randomeString().toUpperCase());
            regpage.setEmail(randomeString() + "@gmail.com"); // randomly generated email
            regpage.setTelephone(randomeNumber());

            String password = randomeAlphaNumberic();

            regpage.setPassword(password);
            regpage.setConfirmPassword(password);

            regpage.acceptPrivacyPolicy();
            regpage.clickContinue();

            // Validate confirmation message
            logger.info("Validating expected Message...");
            String confmsg = regpage.getConfirmationMsg();
            if (confmsg.equals("Your Account Has Been Created!")) { // make sure this matches your actual app message
                Assert.assertTrue(true);
            } else {
                logger.error("Test failed");
                logger.debug("Debug Logs");
                Assert.assertTrue(false); // Should fail if message is not as expected
            }

            // Alternate assertion (commented)
            // Assert.assertEquals(confmsg, "Your Account Has Been Created!");

        } catch (Exception e) {
            logger.error("Exception occurred: " + e.getMessage());
            Assert.fail();
        }

        logger.info("Test case: verify_account_registration finished.");
    }
}
