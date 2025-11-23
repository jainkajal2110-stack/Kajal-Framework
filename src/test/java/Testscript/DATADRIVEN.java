package Testscript;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;



public class DATADRIVEN {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
FileInputStream fis=new FileInputStream("C:\\Users\\H530631\\Desktop\\Selenium.properties");
Properties prop =new Properties();
prop.load(fis);

 String URL = prop.getProperty("url");
 System.out.println(URL);
 String USER = prop.getProperty("username");
 System.out.println(USER);
 String PASSWORD = prop.getProperty("password");
 System.out.println(PASSWORD);


	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get(URL);
	driver.findElement(By.id("user-name")).sendKeys(USER);
	driver.findElement(By.id("password")).sendKeys(PASSWORD);
	driver.findElement(By.id("login-button")).click();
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
	File perm =new File("./shots2/kjkld67j.png");
	FileHandler.copy(temp, perm);
	
	String expected_text="Thank you for your order!\r\n";
	WebElement main_title=driver.findElement(By.xpath("//h2[@class=\"complete-header\"]"));
	String title_text=main_title.getText();
	System.out.println(title_text);
	
	if(title_text.contains(expected_text)) {
		System.out.println("correct");
	}else
		System.out.println("false");
	
	}

}
