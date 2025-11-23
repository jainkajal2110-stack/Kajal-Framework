package objectrepositoy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginpage {

	WebDriver driver;
	public loginpage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
}
   @FindBy(id ="user-name" )
   private WebElement usernametf;
   
   
  @FindBy(id = "password")
  private WebElement passwordtf;
  
  @FindBy(id = "login-button")
  private WebElement loginbutton;
public WebDriver getDriver() {
	return driver;
}

public WebElement getUsernametf() {
	return usernametf;
}

public WebElement getPasswordtf() {
	return passwordtf;
}

public WebElement getLoginbutton() {
	return loginbutton;
}
  
   
   
	
}
