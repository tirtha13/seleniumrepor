package pageObjects;

import org.openqa.selenium.By;

public class Locators {

	By fname=By.xpath("//input[@name='firstname']");
	By lname=By.xpath("//input[@name='lastname']");
	By email=By.xpath("//input[@name='email']");
	By telephone=By.xpath("//input[@name='telephone']");
	By password=By.xpath("//input[@name='password']");
	By confirmpass=By.xpath("//input[@name='confirm']");
	By agree=By.xpath("//input[@name='agree']");
	By submitbutton=By.xpath("//input[@type='submit']");
	By account=By.xpath("//span[@class='caret']");
	By register=By.xpath("//a[text()='Register']");
}

