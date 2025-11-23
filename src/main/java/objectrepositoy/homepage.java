package objectrepositoy;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homepage {
	WebDriver driver;
	public homepage(WebDriver driver) {
	this.driver=driver;
	PageFactory.initElements(driver,this);
	
	
}
	@FindBy(id = "react-burger-menu-btn")
	private WebElement burgerbuttontf;
	@FindBy(xpath ="//a[@class=\"shopping_cart_link\"]")
	private WebElement addtocart;
	@FindBy(id = "add-to-cart-sauce-labs-backpack")
	private WebElement addtocartTab;
	
	@FindBy (id="logout_sidebar_link")
	private WebElement logout;
	@FindBy (id = "about_sidebar_link")
	private WebElement about;
	public WebElement getAbout() {
		return about;
	}
	public WebDriver getDriver() {
		return driver;
	}
	public WebElement getBurgerbuttontf() {
		return burgerbuttontf;
	}
	public WebElement getAddtocart() {
		return addtocart;
	}
	public WebElement getAddtocartbutton() {
		return addtocartTab;
	}
	public WebElement getLogout() {
		return logout;
	}
	
}
