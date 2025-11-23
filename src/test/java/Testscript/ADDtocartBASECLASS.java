package Testscript;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.testng.Assert;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;

public class ADDtocartBASECLASS extends BaseClass{
	@Test
	public void ADDtocartBASECLASStest () throws InterruptedException, IOException {
		Thread.sleep(5000);
		
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("about_sidebar_link")).click();
		
		WebElement thanks = driver.findElement(By.xpath("//h1[@class=\"MuiTypography-root MuiTypography-h1 css-152qxt\"]"));
		File temp =thanks.getScreenshotAs(OutputType.FILE);
		File perm =new File("./shots2/aboutbuil359d1.png");
		FileHandler.copy(temp, perm);
		driver.navigate().to("https://www.saucedemo.com/inventory.html");
		
		String expected_text="Build apps user dr";
		WebElement main_title=driver.findElement(By.xpath("//h1[text()='Build apps users love with AI-driven quality']"));
		String title_text=main_title.getText();
		System.out.println(title_text);
		
		//verfication
		//if(title_text.contains(expected_text)) {
		//	System.out.println("About us page navigated succegfully");
		//}else
			//System.out.println("We are not on correct page");
//hardassertion
   Assert.assertEquals(title_text, expected_text,"incorrect page");
driver.navigate().back();
		}
		
	}



