package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	WebDriver driver;

	public HomePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//a[normalize-space()='Register']")
	WebElement lnkRegister;

	@FindBy(xpath = "//a[normalize-space()='Forgot login info?']")
	WebElement lnkForgetLoginInfo;

	@FindBy(xpath = "//a[normalize-space()='contact']")
	WebElement lnkCustomerCare;
	
	@FindBy(xpath = "//input[@value='Find My Login Info']")
	WebElement btnFindLoginInfo;

	public void clickRegister() {
		lnkRegister.click();
	}

	public void clickForgetLoginInfo() {
		lnkForgetLoginInfo.click();
	}

	public void clickCustomerCare() {
		lnkCustomerCare.click();
	}
	
	public void clickFindLoginInfo() {
		btnFindLoginInfo.click();
	}

}
