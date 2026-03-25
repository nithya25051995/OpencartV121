package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MyAccountpage extends BasePage{
	public MyAccountpage(WebDriver driver) {
		super(driver);
	}
	@FindBy(xpath="//h2[normalize-space()='My Account']") 
	WebElement msgHeading;
	@FindBy(xpath="//a[@class='list-group-item'][normalize-space()='Logout']")
	WebElement logoutlink;
	public boolean isMyAccountPageExists() {
		try {
			 return (msgHeading.isDisplayed());
			}catch(Exception e) {
				return false;
		}
	}
	public void clickLogout() {
		logoutlink.click();
	}
}
