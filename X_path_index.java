package learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_path_index {
	
	public static void main(String[] args) throws Exception {
		
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		
		driver.findElement(By.xpath("//a[text( )='Register']")).click();
		driver.findElement(By.xpath("(//input[@name='Gender'])[1]")).click();
		driver.findElement(By.xpath("(//input[@type='text'])[3]")).sendKeys("maan");
		driver.findElement(By.xpath("(//input[@type='text'])[4]")).sendKeys("karathe");
		driver.findElement(By.xpath("(//input[@type='text'])[5]")).sendKeys("maankarathe46@gmail.com");
		
		driver.findElement(By.xpath("(//input[@class='text-box single-line password'])[1]")).sendKeys("Maan@123");
		driver.findElement(By.xpath("(//input[@class='text-box single-line password'])[2]")).sendKeys("Maan@123");
		
		Thread.sleep(2000);
		driver.findElement(By.xpath("(//input[@type='submit'])[2]")).click();
		
		
	}
	

}
