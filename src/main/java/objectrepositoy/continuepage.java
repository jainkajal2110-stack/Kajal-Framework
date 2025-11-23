package objectrepositoy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class continuepage {
WebDriver driver;
public continuepage(WebDriver driver) {
	// TODO Auto-generated constructor stub
	this.driver=driver;
	PageFactory.initElements( driver,this);
}
    @FindBy(id = "continue")
  private WebElement Continuebutton;
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getContinuebutton() {
		return Continuebutton;
	}
	
		
	}

