package learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Dynamic_Xpath {
	
	public static void main(String[] args) throws Exception {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.flipkart.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//span[@class='b3wTlE']")).click();
		driver.findElement(By.name("q")).sendKeys("Iphone", Keys.ENTER);
		
		WebElement name = driver.findElement(By.xpath("//div[text()='Apple iPhone 15 (Black, 128 GB)']"));
		
		System.out.println(name.getText());   //--> Name
		
		
		WebElement price = driver.findElement(By.xpath("//div[text()='Apple iPhone 15 (Black, 128 GB)']/../..//div[@class='hZ3P6w DeU9vF']"));
        
		System.out.println(price.getText());   //-->price
        
        Thread.sleep(2000);
        driver.quit();
		
	}

}
