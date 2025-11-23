package HelperAttribute;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class Threadpoolsize {

	
	WebDriver driver;
	@Test (invocationCount = 7,threadPoolSize =  3)
	public void amazon() throws InterruptedException{
		{
			driver =new ChromeDriver();
			driver.get("https://www.amazon.in/");
			Reporter.log("Amazon executed",true);
			Thread.sleep(3000);
			driver.close();
		
	}
	
	}
}
