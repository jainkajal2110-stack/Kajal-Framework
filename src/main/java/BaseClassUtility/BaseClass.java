package BaseClassUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import Utility.PropertyfileUtility;
import objectrepositoy.homepage;
import objectrepositoy.loginpage;

public class BaseClass {
	public WebDriver driver;
	public homepage hp;
	public loginpage lp;
	public PropertyfileUtility putil =new PropertyfileUtility();

	@BeforeSuite(groups = {"smoke","Regression"})
	public void configBS() {
		Reporter.log("DB connectivity is true",true);
	}
	@BeforeTest(groups = {"smoke","Regression"})
	public void cobfigBT() {
		Reporter.log("before test is true",true);
	}
	
	
	//@Parameters("Browser")//crossbrowsertesting
	
	@BeforeClass(groups = {"smoke","Regression"})
    public void configBC() throws IOException {
		
		
		PropertyfileUtility putil=new PropertyfileUtility();
		String URL =putil.getDataFromPropertiesFile("url");
		//String BROWSER=Brow;//crossbrowsertesting
		//if (BROWSER.equalsIgnoreCase("chrome")) {
			//driver=new ChromeDriver();
		//}else if (BROWSER.equalsIgnoreCase("edge"))	{
			//driver=new EdgeDriver();
		//}else if (BROWSER.equalsIgnoreCase("firefox"))	{
			//driver=new EdgeDriver();
		//}else
		//{
			//driver=new ChromeDriver();
		

		//}
		 driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get(URL);
		
		Reporter.log("before class is done",true);
		
	}
	@BeforeMethod (groups = {"smoke","Regression"})
	public void configBM() throws IOException {
		String USER =putil.getDataFromPropertiesFile("username");
		String PASSWORD=putil.getDataFromPropertiesFile("password");
		System.out.println(USER);
		System.out.println(PASSWORD);
		loginpage lp=new loginpage(driver);
		lp.getUsernametf().sendKeys(USER);
		lp.getPasswordtf().sendKeys(PASSWORD);
		lp.getLoginbutton().click();
		


		Reporter.log("Login ",true);
	}
	@AfterMethod(groups = {"smoke","Regression"})
	public void configAM() {
		homepage hp=new homepage(driver);
		hp.getBurgerbuttontf().click();
		hp.getLogout().click();
		Reporter.log("Logge dout",true);
	}
	@AfterClass(groups = {"smoke","Regression"})
	public void configAC() {
		driver.close();
		Reporter.log("browser close done",true);
		
	}
	@AfterTest(groups = {"smoke","Regression"})
	public void configAt() {
		Reporter.log("testclose",true);

	}
	@AfterSuite(groups = {"smoke","Regression"})
	public void configAs() {
		Reporter.log("db disconnected",true);

}
}
