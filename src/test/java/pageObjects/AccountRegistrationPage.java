package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {

	WebDriver driver;

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='customer.firstName']")
	WebElement txtFirstName;
	
	@FindBy(xpath = "//input[@id='customer.lastName']")
	WebElement txtLastName;
	
	@FindBy(xpath = "//input[@id='customer.address.street']")
	WebElement txtStreet;
	
	@FindBy(xpath = "//input[@id='customer.address.city']")
	WebElement txtCity;
	
	@FindBy(xpath = "//input[@id='customer.address.state']")
	WebElement txtState;
	
	@FindBy(xpath = "//input[@id='customer.address.zipCode']")
	WebElement txtZipcode;
	
	@FindBy(xpath = "//input[@id='customer.phoneNumber']")
	WebElement txtPhoneNo;
	
	@FindBy(xpath = "//input[@id='customer.ssn']")
	WebElement txtSSN;
	
	@FindBy(xpath = "//input[@id='customer.username']")
	WebElement txtUserName;
	
	@FindBy(xpath = "//input[@id='customer.password']")
	WebElement txtPassword;
	
	@FindBy(xpath = "//input[@id='repeatedPassword']")
	WebElement txtConfirmPassword;
	
	@FindBy(xpath = "//input[@value='Register']")
	WebElement btnRegister;
	
	
	
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);
	}
	
	public void setAddressStreet(String street) {
		txtStreet.sendKeys(street);
	}
	
	public void setAddressCity(String city) {
		txtCity.sendKeys(city);
	}
	
	public void setAddressState(String state) {
		txtState.sendKeys(state);
	}
	
	public void setAddressZipcode(String zipcode) {
		txtZipcode.sendKeys(zipcode);
	}
	
	public void setPhoneNo(String phoneNo) {
		txtPhoneNo.sendKeys(phoneNo);
	}
	
	public void setSSNNumber(String ssn) {
		txtSSN.sendKeys(ssn);
	}
	
	public void setUsername(String uname) {
		txtUserName.sendKeys(uname);
	}
	
	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}
	
	public void setConfirmPassword(String pwd) {
		txtConfirmPassword.sendKeys(pwd);
	}
	
	public void clickRegister() {
		btnRegister.click();
	}
	

}
