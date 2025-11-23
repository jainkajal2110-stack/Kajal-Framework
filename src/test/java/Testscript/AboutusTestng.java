package Testscript;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import BaseClassUtility.BaseClass;
import objectrepositoy.homepage;

public class AboutusTestng extends BaseClass{
   @Test(groups = "regression")
   public void AboutusTestng1() throws IOException, InterruptedException
   {		
		Thread.sleep(3000);
		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
		driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();
		driver.findElement(By.xpath("//a[@class=\"shopping_cart_link\"]")).click();
		driver.findElement(By.id("checkout")).click();
		driver.findElement(By.id("first-name")).sendKeys("fd");
		driver.findElement(By.id("last-name")).sendKeys("f");
		driver.findElement(By.id("postal-code")).sendKeys("2323213");
		driver.findElement(By.id("continue")).click();
		driver.findElement(By.id("finish")).click();
		
		
		
		WebElement thanks = driver.findElement(By.id("checkout_complete_container"));
		File temp =thanks.getScreenshotAs(OutputType.FILE);
		File perm =new File("./shots2/kjkljiojkld67j.png");
		FileHandler.copy(temp, perm);
		
		String expected_text="Thank you for your order!\r\n";
		WebElement main_title=driver.findElement(By.xpath("//h2[@class=\"complete-header\"]"));
		String title_text=main_title.getText();
		System.out.println(title_text);
		/*
		if(title_text.contains(expected_text)) {
			System.out.println("correct");
		}else
			System.out.println("false");
		
		}
*/
	//hardassertion
//Assert.assertEquals(title_text, expected_text,"product not added");

//softassert
SoftAssert soft=new SoftAssert();
soft.assertEquals(title_text, expected_text, "incorrect");
soft.assertAll();
	}
}

