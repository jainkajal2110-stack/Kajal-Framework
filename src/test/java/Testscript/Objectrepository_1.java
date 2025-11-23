package Testscript;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

import Utility.PropertyfileUtility;
import objectrepositoy.checkoutpage;
import objectrepositoy.continuepage;
import objectrepositoy.homepage;
import objectrepositoy.loginpage;

public class Objectrepository_1 {

	public static void main(String[] args) throws IOException, InterruptedException {
		// TODO Auto-generated method stub
		//FileInputStream fis=new FileInputStream("C:\\Users\\H530631\\Desktop\\Selenium.properties");
		//Properties prop =new Properties();
		//prop.load(fis);

		PropertyfileUtility putil=new PropertyfileUtility();
		String URL=putil.getDataFromPropertiesFile("url");
		String USER=putil.getDataFromPropertiesFile("username");
		String PASSWORD=putil.getDataFromPropertiesFile("password");
		// String URL = prop.getProperty("url");
		// System.out.println(URL);
		 //String USER = prop.getProperty("username");
		// System.out.println(USER);
		// String PASSWORD = prop.getProperty("password");
		// System.out.println(PASSWORD);


			WebDriver driver=new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			driver.get(URL);
			
			//applied webelements from object repo:login
			loginpage lp=new loginpage(driver);
			homepage hp=new homepage(driver);
			lp.getUsernametf().sendKeys(USER);
			lp.getPasswordtf().sendKeys(PASSWORD);
			lp.getLoginbutton().click();
			
			
			
			//driver.findElement(By.id("user-name")).sendKeys(USER);
			//driver.findElement(By.id("password")).sendKeys(PASSWORD);
			//driver.findElement(By.id("login-button")).click();
			Thread.sleep(3000);
			hp.getAddtocartbutton().click();
			//driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
			//driver.findElement(By.id("add-to-cart-sauce-labs-bike-light")).click();
			//driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
			//driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
			//driver.findElement(By.id("add-to-cart-sauce-labs-onesie")).click();
			hp.getAddtocart().click();
			//driver.findElement(By.xpath("//a[@class=\"shopping_cart_link\"]")).click();
			//driver.findElement(By.id("checkout")).click();
			checkoutpage cp=new checkoutpage(driver);
			cp.getCheckoutbutton().click();
			
			FileInputStream fis1=new FileInputStream("C:\\Users\\H530631\\Desktop\\datadriven_excel.xlsx");
			Workbook	wb=WorkbookFactory.create(fis1);
			String firstname=wb.getSheet("Sheet2").getRow(0).getCell(1).getStringCellValue();
			String lastname=wb.getSheet("Sheet2").getRow(1).getCell(1).getStringCellValue();
			String postalcode=wb.getSheet("Sheet2").getRow(2).getCell(1).getStringCellValue();
			//driver.findElement(By.id("first-name")).sendKeys("fd");
			//driver.findElement(By.id("last-name")).sendKeys("f");
			//driver.findElement(By.id("postal-code")).sendKeys("2323213");
			driver.findElement(By.id("first-name")).sendKeys(firstname);
			driver.findElement(By.id("last-name")).sendKeys(lastname);
			driver.findElement(By.id("postal-code")).sendKeys(postalcode);
			//driver.findElement(By.id("continue")).click();
			continuepage cp1=new continuepage(driver);
			cp1.getContinuebutton().click();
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
			//driver.navigate().back();
			//driver.navigate().back();

			//driver.navigate().back();
			//driver.navigate().back();
			hp.getBurgerbuttontf().click();
			hp.getAbout().click();
			driver.navigate().back();
			hp.getBurgerbuttontf().click();
            hp.getLogout().click();
			}
     

		

	}


