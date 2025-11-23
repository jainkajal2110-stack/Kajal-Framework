package objectrepositoy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class checkoutpage {
	
	WebDriver driver;
	public checkoutpage (WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver,this);
		
		
	}

	@FindBy(id = "checkout")
	private WebElement checkoutbutton;
	public WebDriver getDriver() {
		return driver;
	}

	public WebElement getCheckoutbutton() {
		return checkoutbutton;
	}
	
}
