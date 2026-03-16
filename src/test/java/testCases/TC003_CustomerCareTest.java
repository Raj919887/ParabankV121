package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CustomerCarePage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC003_CustomerCareTest extends BaseClass {

	@Test(groups = { "Sanity", "Master" })
	public void verify_CustomeCare() {
		logger.info("*** Starting TC003_CustomerCareTest ***");
		try {

			// HomePage
			HomePage hp = new HomePage(driver);
			hp.clickCustomerCare();
			
			// CustomerCarePage
			CustomerCarePage ccp=new CustomerCarePage(driver);
			ccp.setName(randomString());
			ccp.setEmail(randomAlphaNumeric());
			ccp.setPhone(randomNumeric());
			ccp.setMessage();
			
			Thread.sleep(3000);
			
			ccp.clickBtn();
			
			
		} catch (Exception e) {
			Assert.fail();
		}
		logger.info("*** Finished TC003_CustomerCareTest ***");


	}
}
