package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CustomerLookupPage extends BasePage {
	
	WebDriver driver;
	
	public CustomerLookupPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath = "//input[@id='firstName']")
	WebElement txtFirstName;
	
	@FindBy(xpath = "//input[@id='lastName']")
	WebElement txtLastName;
	
	@FindBy(xpath = "//input[@id='address.street']")
	WebElement txtAddress;
	
	@FindBy(xpath = "//input[@id='address.city']")
	WebElement txtCity;
	
	@FindBy(xpath = "//input[@id='address.state']")
	WebElement txtState;
	
	@FindBy(xpath = "//input[@id='address.zipCode']")
	WebElement txtZipcode;
	
	@FindBy(xpath = "//input[@id='ssn']")
	WebElement txtSSN;
	
	@FindBy(xpath = "//input[@value='Find My Login Info']")
	WebElement btnFindUser;
	
	
	public void setFirstName(String fname) {
		txtFirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname) {
		txtLastName.sendKeys(lname);
	}
	
	public void setAddressStreet(String street) {
		txtAddress.sendKeys(street);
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
	
	public void setSSNNumber(String ssn) {
		txtSSN.sendKeys(ssn);
	}
	
	public void clickFindCustomerInfo() {
		btnFindUser.click();
	}
	

}
