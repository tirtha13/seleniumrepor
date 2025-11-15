package testCases;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.core.config.Loggers;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

//import com.beust.jcommander.Parameter;
//import com.beust.jcommander.Parameters

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import utilities.ExtentReporterManeger;

public class BaseClass extends ExtentReporterManeger {

	public static WebDriver driver;
	public Loggers logger;
	public Properties p;
//	ExtentReporterManeger extentreport=new ExtentReporterManeger();
	
	
	
	@BeforeClass(groups="regression")
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException {
		
		FileReader file=new FileReader("C:\\Users\\tirth\\eclipse-workspace\\OpenCart121\\src\\test\\resources\\config.properties");
		p =new Properties();
		p.load(file);
		
		if(br.toLowerCase().equals("chrome")) {
		driver=new ChromeDriver();
		
		}
		else  {
			driver=new EdgeDriver();
		}
		
		
		
		driver.manage().deleteAllCookies();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(p.getProperty("baseurl"));
		onstart();
		
		
		
		
	}
	@AfterClass
	public void close() {
		 driver.quit();
		 onfinish();
	}
	
public String randomstring() {
		
		String normalstring=RandomStringUtils.randomAlphabetic(5);
		return normalstring;		
	}
	public String integernumer() {

		
		String normalstring=RandomStringUtils.randomNumeric(10);
		return normalstring;	
	}
	public String passwordgenerate() {
		String Password=RandomStringUtils.randomAlphanumeric(9);
		String Passwordorginal=Password+"@";
		return Passwordorginal;
		
	}
	public String captureScreen() {
		
		String timestamp=new SimpleDateFormat("YYYY.MM.dd.HH.mm.ss").format(new Date());
		TakesScreenshot takesScreenshot =(TakesScreenshot) driver;
		File sourceFile=takesScreenshot.getScreenshotAs(OutputType.FILE);
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\"+timestamp+".png";
		File targetFile =new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return targetFilePath;
		
		
	}
	
}
