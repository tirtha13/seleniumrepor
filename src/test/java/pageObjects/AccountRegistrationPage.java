package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class AccountRegistrationPage extends BasePage {

	public AccountRegistrationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}

	WebElement fName=driver.findElement(By.xpath("//input[@name='firstname']"));
	WebElement lName=driver.findElement(By.xpath("//input[@name='lastname']"));
	WebElement eMail=driver.findElement(By.xpath("//input[@name='email']"));  
	WebElement telephone=driver.findElement(By.xpath("//input[@name='telephone']"));
	WebElement password=driver.findElement(By.xpath("//input[@name='password']"));
	WebElement confirmPassword=driver.findElement(By.xpath("//input[@name='confirm']"));
	WebElement agreeButton=driver.findElement(By.xpath("//input[@name='agree']"));
	WebElement continueButton=driver.findElement(By.xpath("//input[@type='submit']"));
	
	public void firstnamefill(String firstname) throws InterruptedException {
		Thread.sleep(4000);
		fName.sendKeys(firstname);
	}
	
	public void lastnamefill(String lastname) {
		lName.sendKeys(lastname);
	}
	public void emailfill(String email) {
	   eMail.sendKeys(email);
	}
	public void telephonefill(String telephoneno) {
	
		telephone.sendKeys(telephoneno);
	}
	public void passwordfill(String PassWord) {
		password.sendKeys(PassWord);
	}
	public void confirmpasswordfill(String confirmpassword) {
		confirmPassword.sendKeys(confirmpassword);
	}
	public void privacypolicy() {
		agreeButton.click();
	}
	public void submitbutton() {
		continueButton.click(); 
	}
}
