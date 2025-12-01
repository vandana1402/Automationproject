package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;

public class HouseofemBase {
	public static WebDriver driver;
	 @BeforeTest
	 public void setup() {
		 driver=new ChromeDriver();
		 driver.get("https://www.houseofem5.com");
		 
	 }
	  
		
		@AfterMethod
		public void tearDown() {
			driver.close();
		}

	}

