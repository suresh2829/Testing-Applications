package learninglocators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_path_by_axes {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//a[text()='14.1-inch Laptop']/ancestor::div[@class='product-item']/descendant::input")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.partialLinkText("shopping")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//div[@class='page shopping-cart-page']/descendant::a[text()='14.1-inch Laptop']/ancestor::tr/descendant::input[@name='removefromcart']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@name='updatecart']")).click();
		
	}

}
