package testCases;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountpage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass{
	
	@Test(dataProvider = "LoginData",dataProviderClass = DataProviders.class,groups="Datadriven")
	public void verify_loginDDT(String email,String pass,String exp) {
		
		logger.info(".......Started TC003_LoginDDT.........");
		//HomePage
		try {
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//LoginPage
		LoginPage lp=new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pass);
		lp.buttonClick();
		
		//MyAccountPage
		MyAccountpage map=new MyAccountpage(driver);
		boolean targetpage=map.isMyAccountPageExists();
		//data valid - login success - test pass
		//				login fail-test fail
		if(exp.equalsIgnoreCase("valid")) {
			if(targetpage==true) {
				map.clickLogout();
				Assert.assertTrue(true);
			}
			else {
				Assert.assertTrue(false);
			}
		}
		if(exp.equalsIgnoreCase("invalid")) {
			if(targetpage==true) {
				map.clickLogout();
				Assert.assertTrue(false);
			}
			else {
				Assert.assertTrue(true);
			}
		}}
		catch(Exception e) {
			Assert.fail();
		}
		
		logger.info(".......finished TC003_LoginDDT.........");
	}

}
