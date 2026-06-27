package learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_path_attribute {
	
	public static void main(String[] args) throws Exception {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.facebook.com/");
	Thread.sleep(2000);
	
	driver.findElement(By.xpath("//input[@id='_R_1h6kqsqppb6amH1_']")).sendKeys("Faizal@gmail.com");
    driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Fairat");
    Thread.sleep(2000);
    driver.findElement(By.xpath("//*[name( )= 'path'  and @clip-rule = 'evenodd']")).click();
    
    driver.findElement(By.xpath("//*[name()='svg' and @class = 'x1lliihq x2lah0s x1k90msu x2h7rmj x1qfuztq x198g3q0 xxk0z11 xvy4d1p'")).click();
    // driver.findElement(By.xpath("//div[@aria-label='Log in']")).click();	
	}

}
