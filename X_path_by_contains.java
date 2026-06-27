package learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_path_by_contains {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//input[contains(@autocomplete,'user')]")).sendKeys("mandysuresh46@gmail.com");
		driver.findElement(By.xpath("(//input[contains(@class,'xzsf02u ')])[2]")).sendKeys("Suresh@2807");
	}

}
