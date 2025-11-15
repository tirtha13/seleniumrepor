package utilities;

import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestResult;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import testCases.BaseClass;

public class ExtentReporterManeger {
	
	public ExtentSparkReporter sparkreport;
	public ExtentReports extent;
	public ExtentTest test;
	
	String Repname;
	
	public void onstart() {
		String timestamp=new SimpleDateFormat("YYYY.MM.dd.HH.mm.ss").format(new Date());
		
		Repname="Test-Report"+timestamp+".html";
		
		sparkreport= new ExtentSparkReporter(".\\reports\\"+Repname);
		
		sparkreport.config().setDocumentTitle("Opencart Automation Suite");
		sparkreport.config().setReportName("Functional Testing");
		
		sparkreport.config().setTheme(Theme.DARK);
		
		extent =new ExtentReports();
		extent.attachReporter(sparkreport);
		extent.setSystemInfo("ENV", "QA");
		
		
		
	}
	
	public void onsuccess(String imgpath) {
		test =extent.createTest("Funtional Tezst");
		test.log(Status.PASS, "Passed");
//		String imgpath=new BaseClass().captureScreen();
		test.addScreenCaptureFromPath(imgpath, "Screenshot");
		
	}
	public void onfinish() {
		
		extent.flush();
		
	}

}
