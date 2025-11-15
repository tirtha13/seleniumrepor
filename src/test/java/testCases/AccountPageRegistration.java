package testCases;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.*;
import utilities.ExtentReporterManeger;

import org.slf4j.Logger;

public class AccountPageRegistration extends BaseClass{
  
//	ExtentReporterManeger extentreport=new ExtentReporterManeger();
	
	
	@Test(groups={"regression","master"}, priority = 1)
	public void creatingaccount() throws InterruptedException {
		
		
		HomePage hp=new HomePage(driver);
		hp.clickMyaccountbutton();
		Thread.sleep(3000);
		hp.registrationbuttonclick();
		
		
		AccountRegistrationPage accountreg=new AccountRegistrationPage(driver);
		
		String Password=passwordgenerate(); 
		
		accountreg.firstnamefill(randomstring());
		accountreg.lastnamefill(randomstring());
		String Imgpath=captureScreen();
		
		accountreg.emailfill(randomstring()+"@gmail.com");
		accountreg.telephonefill(integernumer());
		accountreg.passwordfill(Password);
		accountreg.confirmpasswordfill(Password);
		accountreg.privacypolicy();
		accountreg.submitbutton();
		onsuccess(Imgpath);
		Thread.sleep(6000);
	}
	
	
	
	
}
