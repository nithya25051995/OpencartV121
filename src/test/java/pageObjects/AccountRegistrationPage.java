package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage {
	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//input[@id='input-firstname']") 
	WebElement firstname;
	@FindBy(xpath="//input[@id='input-lastname']") 
	WebElement lastname;
	@FindBy(xpath="//input[@id='input-email']") 
	WebElement txtemail;
	@FindBy(xpath="//input[@id='input-telephone']") 
	WebElement phone;
	@FindBy(xpath="//input[@id='input-password']") 
	WebElement password;
	@FindBy(xpath="//input[@id='input-confirm']") 
	WebElement confpassword;
	@FindBy(xpath="//input[@name='agree']") 
	WebElement privacypolicy;
	@FindBy(xpath="//input[@value='Continue']") 
	WebElement continuebutton;
	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']") 
	WebElement msgConfirmation;
	
	public void setFirstName(String fname) {
		firstname.sendKeys(fname);
	}
	public void setLastName(String lname) {
		lastname.sendKeys(lname);
	}
	public void setEmail(String email) {
		txtemail.sendKeys(email);
	}
	public void setTelephone(String tphone) {
		phone.sendKeys(tphone);
	}
	public void setPassword(String pass) {
		password.sendKeys(pass);
	}
	public void setConfirmPassword(String pass) {
		confpassword.sendKeys(pass);
	}
	public void checkPolicy() {
		privacypolicy.click();
	}
	public void clickButton() {
		continuebutton.click();
	}
	
	public String getConfirmationMsg() {
		try {
			return msgConfirmation.getText();
		}
		catch(Exception e) {
			return (e.getMessage());
		}
	}
	
	
	

}
