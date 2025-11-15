package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage extends BasePage {

	public HomePage(WebDriver driver) {
		super(driver);
		
	}
	Locators locators =new Locators();
	
	
	
	String registrationbutton="(//span[text()='Register'])";
	
//	Locators locators =new Locators(driver);
	
	public void clickMyaccountbutton() throws InterruptedException {
		WebElement accountbutton=driver.findElement(locators.account);
		accountbutton.click();
		 Thread.sleep(2000);
		
	}
	
//	WebElement registerbutton=driver.findElement(By.xpath("(//span[text()='Register'])"));
	public void registrationbuttonclick() throws InterruptedException {
		WebElement register=driver.findElement(locators.register);
		register.click();
		
		Thread.sleep(1000);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	
	
	
	

}
