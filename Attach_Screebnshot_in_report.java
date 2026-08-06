package Learning_TestNG;

import org.testng.annotations.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
//import com.aventstack.extentreports.model.service.ReportFilterService;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import generic_utilities.File_utility;
import objectRepository.LoginPage;
import objectRepository.WelcomePage;

public class Attach_Screebnshot_in_report {
	
	@Test
	public void loginTest() {
		
		ExtentSparkReporter spark = new ExtentSparkReporter("./src/test/resources/reports/DWS_report_ss2.html");
		ExtentReports reports = new ExtentReports();
		reports.attachReporter(spark);
		ExtentTest test = reports.createTest("loginTest");
		
		WebDriver driver = new ChromeDriver();
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		driver.manage().window().maximize();
		driver.get(File_utility.getProperty("url"));
		test.log(Status.INFO, "Welcome page Should be displayed");
		test.addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64),"welcome page");
		
		
		WelcomePage wp = new WelcomePage(driver);
		wp.getLoginLink().click();
		test.log(Status.INFO, "login page should displayed");
		test.addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64),"login page");
		
		LoginPage lp = new LoginPage(driver);
		lp.getEmailTF().sendKeys(File_utility.getProperty("email"));
		lp.getPasswordTF().sendKeys(File_utility.getProperty("password"));
		lp.getLoginButton().click();
		test.log(Status.PASS,"user logged in successfully");
		test.addScreenCaptureFromBase64String(ts.getScreenshotAs(OutputType.BASE64), "Home page");
		reports.flush();
		driver.quit();
	
	}
	

}
