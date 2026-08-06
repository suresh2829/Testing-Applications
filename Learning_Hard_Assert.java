package Learning_TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
//import org.testng.asserts.SoftAssert;

import generic_utilities.File_utility;

public class Learning_Hard_Assert {
	
	@Test
	public void LoginTest()
	{
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get(File_utility.getProperty("url"));
		
		//SoftAssert ast = new SoftAssert();
		
		Assert.assertEquals(driver.getTitle(), "Demo Web Shop" , "Welcome page not displayed");
		driver.findElement(By.linkText("Log in")).click();
		
		Assert.assertEquals(driver.getCurrentUrl().contains("login") , true , "Login page not displayed");
		driver.findElement(By.id("Email")).sendKeys(File_utility.getProperty("email"));
		driver.findElement(By.id("Password")).sendKeys(File_utility.getProperty("password"));
		driver.findElement(By.xpath("//input[@value= 'Log in']")).click();
		

		WebElement account = driver.findElement(By.xpath("//div[@class='header']/descendant::a[@class='account']"));
		Assert.assertEquals(account.getText(), File_utility.getProperty("email"),"Login Failed");
		driver.quit();
		
		
	}

}
