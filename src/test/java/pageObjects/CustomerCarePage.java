package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CustomerCarePage extends BasePage {

	WebDriver driver;

	public CustomerCarePage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='name']")
	WebElement txtName;

	@FindBy(xpath = "//input[@id='email']")
	WebElement txtEmail;

	@FindBy(xpath = "//input[@id='phone']")
	WebElement txtPhone;

	@FindBy(xpath = "//textarea[@id='message']")
	WebElement txtMessage;

	@FindBy(xpath = "//input[@value='Send to Customer Care']")
	WebElement btnSendCustomer;

	public void setName(String name) {
		txtName.sendKeys(name);
	}

	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}

	public void setPhone(String phoneNo) {
		txtPhone.sendKeys(phoneNo);
	}

	public void setMessage() {
		txtMessage.sendKeys("This is conformation email about your account verification ");
	}

	public void clickBtn() {
		btnSendCustomer.click();
	}

}
