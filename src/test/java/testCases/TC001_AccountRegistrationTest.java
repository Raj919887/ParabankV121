package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass {
	
	
	@Test(groups = { "Regression","Master"})
	public void verify_account_registration() throws InterruptedException {

		logger.info("**** Starting TC001_AccountRegistrationTest  ****");

		try {
			HomePage hp = new HomePage(driver);
			Thread.sleep(2000);
			hp.clickRegister();
			logger.info("* Clicked on Register link *");

			AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
			// regpage.setUserName(randomString().toUpperCase());
			logger.info("* Providing Customer details *");
			regpage.setFirstName(randomString());
			regpage.setLastName(randomString());
			//regpage.setAddressStreet(randomString());
			regpage.setAddressCity(randomString());
			regpage.setAddressState(randomString());
			regpage.setAddressZipcode(randomString());
			regpage.setPhoneNo(randomNumeric());
			regpage.setSSNNumber(randomNumeric());
			
			regpage.setUsername(randomString());
			String password=randomNumeric();
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			
			Thread.sleep(3000);
			
			regpage.clickRegister();
			


			
			//regpage.setCountry("India");
			// regpage.setClickRegister();
		} catch (Exception e) {
			logger.error("* Test failed... *");
			logger.debug("* Debug logs... *");
			Assert.fail();
		}
		logger.info("**** Finished TC001_AccountRegistrationTest  ****");

	}
	

}
