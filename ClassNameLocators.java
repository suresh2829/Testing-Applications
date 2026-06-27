package learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClassNameLocators {
	
	public static void main(String[] args) throws Exception {
		

		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(4000);
		
        driver.findElement(By.className("oxd-input")).sendKeys("Admin");
        
        
        // We cannot use this because multiple elements have same classname
		
	}

}
