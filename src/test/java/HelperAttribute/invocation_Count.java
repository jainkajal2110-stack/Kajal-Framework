package HelperAttribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class invocation_Count {

	WebDriver driver;
	@Test(invocationCount = 5)
	
	public void amazon(){
		{
			driver =new ChromeDriver();
			driver.get("https://www.amazon.in/");
			Reporter.log("Amazon executed",true);
			driver.close();
			
		}
	}
		@Test(invocationCount = 5)
		
		public void Myntra(){
			{
				driver =new ChromeDriver();
				driver.get("https://www.myntra.com/");
				Reporter.log("Myntra executed",true);
				driver.close();
				
			}
		
	}
	
	
	
}
