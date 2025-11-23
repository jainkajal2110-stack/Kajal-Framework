package Testscript;

import java.util.Set;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

public class facebook extends BaseClass{
	@Test(groups = "Regression")
	public void facebooktest() throws InterruptedException {

	Thread.sleep(3000);
	driver.findElement(By.linkText("Facebook")).click();
	
	
	String parent_id=driver.getWindowHandle();
	Set<String>allIds=driver.getWindowHandles();
	allIds.remove(parent_id);
	
	for (String id: allIds) {
		driver.switchTo().window(id);
		driver.findElement(By.name("email")).sendKeys("kajal");
	}
	driver.switchTo().window(parent_id);
	driver.navigate().to("https://www.saucedemo.com/inventory.html");
	}
	
	}
	
	


	

