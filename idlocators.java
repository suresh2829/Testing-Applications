package learninglocators;

import org.openqa.selenium.By;
//import org.openqa.selenium.By.ById;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class idlocators {
	
	public static void main(String[] args)throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		Thread.sleep(2000);
		
		// Find the locators of email text field -> Locators -> HTML
	   By id =	By.id("_R_1h6kqsqppb6amH1_");
	   
	   
	   // Find the email Text field ->find Element
	   WebElement  EmailTF =driver.findElement(id);
	   
	   // Enter the mail
	   EmailTF.sendKeys("mandysuresh46@gmail.com");
	  
	  
//	    By id2 =  By.id("_R_1hmkqsqppb6amH1_");
//	    WebElement passTF = Webdriver.findElement(id2);
//	    passTF.sendKeys("Suresh234");
	    
	    driver.findElement(By.id("_R_1hmkqsqppb6amH1_")).sendKeys("Admin");
	   
	}
	

}
