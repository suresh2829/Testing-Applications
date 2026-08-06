package Learning_TestNG;

import java.io.FileInputStream;
import java.io.FileNotFoundException;


import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import generic_utilities.File_utility;

public class Data_Driven_Testing_From_Excel_File  {
	
	//private static final String url = null;

	@Test
	public void registerTest() throws Exception {
		
		//create a java representation object for external file (File not found exception)
		 FileInputStream fis =  new FileInputStream("./src/test/resources/testScriptData.xlsx");
		 
		 //Open the workbook in read (Fetch the data) mode (IO & EncryptedDocumentException)
		  Workbook book = WorkbookFactory.create(fis);
		  
		// Go to the specific sheet by using sheet name
		 Sheet sheet = book.getSheet("Register");
		 
		 //Go to the specific row by using the index
		  Row row = sheet.getRow(1);
		  
		 Cell cell = row.getCell(0);
		 String gender = cell.toString();
		 
		      //or
		 
		  String firstname = row.getCell(1).toString();
		  String lastname = row.getCell(2).toString();
		  String email = row.getCell(3).toString();
		  String password = row.getCell(4).toString();
		  String confirmpassword = row.getCell(5).toString();
		  
		  
		  WebDriver driver = new ChromeDriver();
		  driver.manage().window().maximize();
	      driver.get(File_utility.getProperty("url"));
	      driver.findElement(By.linkText("Register")).click();
	      
	      if(gender.equals("Male")) {
	    	  driver.findElement(By.id("gender-male")).click();
	    	  }
	      else if(gender.equals("Female")) {
	    	  driver.findElement(By.id("gender-female")).click();
	      }
	      
	      driver.findElement(By.id("FirstName")).sendKeys(firstname);
	      driver.findElement(By.id("LastName")).sendKeys(lastname);
	      driver.findElement(By.id("Email")).sendKeys(email);
	      driver.findElement(By.id("Password")).sendKeys(password);
	      driver.findElement(By.id("ConfirmPassword")).sendKeys(confirmpassword);
	      Thread.sleep(2000);
	      driver.findElement(By.id("register-button")).click();
	      
	      }




		  
		  
		  
		 
	


}
