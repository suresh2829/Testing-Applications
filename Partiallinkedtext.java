package learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Partiallinkedtext {
	
	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.partialLinkText("Reg")).click();
		driver.findElement(By.id("register-button")).click();
		driver.findElement(By.name("FirstName")).sendKeys("Suresh");
		driver.findElement(By.id("LastName")).sendKeys("G");
		driver.findElement(By.name("Email")).sendKeys("mandysuresh46@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("Suresh@2807");
		driver.findElement(By.name("ConfirmPassword")).sendKeys("Suresh@2807");
		driver.findElement(By.className("register-next-step-button")).click();
		
	}

}
