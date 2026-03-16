package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.LoginPage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	
	@Test(groups = {"Sanity","Master"})
	public void verify_Login() {
		logger.info("*** Starting TC002_LoginTest ***");
		try {
		
		// LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.setUsername(p.getProperty("uname"));
		lp.setPassword(p.getProperty("password"));
		
		Thread.sleep(3000);
		
		lp.clickLogin();
	
		}
		catch (Exception e) {
			Assert.fail();
		}
		logger.info("*** Finished TC002_LoginTest ***");
	}
	

}
