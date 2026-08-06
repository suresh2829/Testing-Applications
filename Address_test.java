package Test_Script;

import java.io.FileInputStream;
import java.time.Duration;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import generic_utilities.Base_test;



public class Address_test extends Base_test{
	
	
	@DataProvider
	public String[][] data_provider()throws Exception {
		
			FileInputStream fis = new FileInputStream("./src/test/resources/testScriptData.xlsx");
			
			Workbook book1 = WorkbookFactory.create(fis);
			Sheet sheet = book1.getSheet("Address");
			int rowNum1 = sheet.getPhysicalNumberOfRows();
			
			int cellNum = sheet.getRow(0).getPhysicalNumberOfCells();
			
			String[][] data = new String[rowNum1-1][cellNum];
			
			for(int i=1;i<rowNum1;i++) {
				for(int j=0;j<cellNum;j++) {
					
					data[i-1][j] = sheet.getRow(i).getCell(j).toString();
					
				}
				
			}
			return data;
		
		
	}

	@Test(dataProvider = "data_provider",priority = 1 , groups = "smoke")
	public void add_to_address_test(String First_Name, String Last_Name, String Email, String Company, String Country , String State_Province, String City, String Address1, String Address2, String ZipPostalCode ,String PhoneNumber,String FaxNumber) {
		driver.findElement(By.linkText("Addresses")).click();
		driver.findElement(By.xpath("//input[@value='Add new']")).click();
		driver.findElement(By.id("Address_FirstName")).sendKeys(First_Name);
		driver.findElement(By.id("Address_LastName")).sendKeys(Last_Name);
		driver.findElement(By.id("Address_Email")).sendKeys(Email);
		driver.findElement(By.id("Address_Company")).sendKeys(Company);
		driver.findElement(By.id("Address_CountryId")).sendKeys(Country);
		driver.findElement(By.id("Address_StateProvinceId")).sendKeys(State_Province);
		driver.findElement(By.id("Address_City")).sendKeys(City);
		driver.findElement(By.id("Address_Address1")).sendKeys(Address1);
		driver.findElement(By.id("Address_Address2")).sendKeys(Address2);
		driver.findElement(By.id("Address_ZipPostalCode")).sendKeys(ZipPostalCode);
		driver.findElement(By.id("Address_PhoneNumber")).sendKeys(PhoneNumber);
		driver.findElement(By.id("Address_FaxNumber")).sendKeys(FaxNumber);
		driver.findElement(By.xpath("//input[@class='button-1 save-address-button']")).click();
		Reporter.log("\t\t Address added to the webshop",true);
		
	}
	
	
	@Test(priority = 2 , groups = "functional")
	public void Update_Address_test()throws Exception {
		driver.findElement(By.linkText("Addresses")).click();
		driver.findElement(By.xpath("//strong[text()='Karthik Kumar']/ancestor::div[@class='title']/following-sibling::div[@class='buttons']/descendant::input[@value='Edit']")).click();
		
		WebElement address_update = driver.findElement(By.id("Address_Address2"));
		address_update.clear();
		address_update.sendKeys("Ayapakkam");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@class='button-1 save-address-button']")).click();
		Thread.sleep(2000);
		
		Assert.assertEquals(address_update.getAttribute("value"),"Ayapakkam" ,"Address not updated ");
		Reporter.log("\t\t Address updated sucessfully",true);	
		
	}

	@Test(priority = 3 , groups = "adhoc")
	public void delete_address_test() { 
		driver.findElement(By.linkText("Addresses")).click();
		WebElement delete_the_product = driver.findElement(By.xpath("//strong[text()='Rohit Patel']/ancestor::div[@class='title']/following-sibling::div[@class='buttons']/descendant::input[contains(@class,'button-2 delete-address-button')]"));
		delete_the_product.click();
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.accept();
		
		Assert.assertTrue(driver.findElements(By.xpath("//strong[text()='Rohit Patel']")).isEmpty(), "Address not deleted");
		Reporter.log("\t\t Address deleted successfully",true);
		
		
	}


}