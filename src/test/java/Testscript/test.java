package Testscript;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class test {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.id("react-burger-menu-btn")).click();
		driver.findElement(By.id("about_sidebar_link")).click();
		
		WebElement thanks = driver.findElement(By.xpath("//div[@class=\"MuiBox-root css-i3pbo\"]"));
		File temp =thanks.getScreenshotAs(OutputType.FILE);
		File perm =new File("./shots2/aboutss1.png");
		FileHandler.copy(temp, perm);
		
		
		String expected_text="Build apps users love with AI-driven quality";
		WebElement main_title=driver.findElement(By.xpath("//div[@class=\"MuiBox-root css-i3pbo\"]"));
		String title_text=main_title.getText();
		System.out.println(title_text);
		
		if(title_text.contains(expected_text)) {
			System.out.println("correct");
		}else
			System.out.println("false");
		
		

		driver.navigate().back();
		driver.findElement(By.id("react-burger-menu-btn")).click();
        driver.findElement(By.id("logout_sidebar_link")).click();
		    
	}

}
