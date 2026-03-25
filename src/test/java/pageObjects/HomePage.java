package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage{
	public HomePage(WebDriver driver) {
		super(driver);		
	}
	@FindBy(xpath="//span[normalize-space()='My Account']") WebElement myaccount;
	@FindBy(xpath="//a[normalize-space()='Register']") WebElement Register;
	@FindBy(xpath="//a[normalize-space()='Login']") WebElement Login;
	public void clickMyAccount() {
		myaccount.click();
	}
	public void clickRegister() {
		 Register.click();
	}
	public void clickLogin() {
		Login.click();
	}

}
