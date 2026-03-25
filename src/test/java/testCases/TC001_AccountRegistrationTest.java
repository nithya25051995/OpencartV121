package testCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass{
	
	@Test(groups= {"Regression","master"})
	public void verify_account_registration() {
		try {
		logger.info("started TC001_AccountRegistrationTest");
		HomePage hp= new HomePage(driver);
		
		hp.clickMyAccount();
		logger.info("Clicked on my account");
		hp.clickRegister();
		logger.info("Clicked on my register link");
		AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
		logger.info("Providing customer details");
		regpage.setFirstName(randomeString().toUpperCase());
		regpage.setLastName(randomeString().toUpperCase());
		regpage.setEmail(randomeString()+"@gmail.com");
		regpage.setTelephone(randomeNumber());
		String password=randomeAlphanumeric();
		regpage.setPassword(password);
		regpage.setConfirmPassword(password);
		regpage.checkPolicy();
		regpage.clickButton();
		logger.info("Validating expected message");
		String cfrmsg=regpage.getConfirmationMsg();
		if(cfrmsg.equals("Your Account Has Been Created!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test failed");
			logger.debug("Debug logs....");
			Assert.assertTrue(false);
			
			
		}
		//Assert.assertEquals(cfrmsg, "Yours Account Has Been Created!");
		}catch(Exception e) {
			
			Assert.fail();
		}
		logger.info("Finished TC001_AccountRegistrationTest page");
		
		
	}
	

}
