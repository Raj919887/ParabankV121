package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CustomerLookupPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC004_CustomerLookupTest {
	
	public class TC002_LoginTest extends BaseClass 
	{
		
		@Test(groups = {"Sanity","Master"})
		public void verify_CustomeLookup() {
			logger.info("*** Starting TC004_CustomerLookupTest ***");
			try {
				
				//HomePage
				HomePage hp=new HomePage(driver);
				hp.clickForgetLoginInfo();
				
				// CustomerLookupPage
				CustomerLookupPage clp=new CustomerLookupPage(driver);
				clp.setFirstName(randomString());
				clp.setLastName(randomString());
				clp.setAddressStreet(randomString());
				clp.setAddressCity(randomString());
				clp.setAddressState(randomString());
				clp.setAddressZipcode(randomNumeric());
				clp.setSSNNumber(randomNumeric());
				
				Thread.sleep(3000);
				
				clp.clickFindCustomerInfo();
				
				
			} catch (Exception e) 
			{
				Assert.fail();
			}
			logger.info("*** Finished TC004_CustomerLookupTest ***");
			}
			}

}
