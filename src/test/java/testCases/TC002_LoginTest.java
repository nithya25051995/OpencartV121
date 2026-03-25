package testCases;

import java.util.logging.LogManager;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountpage;
import testBase.BaseClass;

public class TC002_LoginTest extends BaseClass {
	@Test(groups={"sanity","master"})
	public void verify_login()
	{
		logger.info(".......Starting TC002_LoginTest ......");
		try {
		
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		LoginPage lg=new LoginPage(driver);
		lg.setEmail(p.getProperty("email"));
		lg.setPassword(p.getProperty("pass"));
		lg.buttonClick();
		MyAccountpage mp=new MyAccountpage(driver);
		boolean targetpage=mp.isMyAccountPageExists();
		Assert.assertTrue(targetpage);
		}
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info(".......Finished TC002_LoginTest ......");
	}

}
