package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomeModule {
	@FindBy (className = "ico-register")
	private WebElement register;
	
	@FindBy (className = "ico-login")
	private WebElement login;
	
	@FindBy (className = "ico-cart")
	private WebElement cart;
	
	@FindBy (className = "ico-wishlist")
	private WebElement wishlist;
	
	@FindBy (xpath = "//input[@id='pollanswers-1']")
	private WebElement radio1;
	
	@FindBy (id = "pollanswers-2")
	private WebElement radio2;
	
	@FindBy (id = "pollanswers-3")
	private WebElement radio3;
	
	@FindBy (id = "pollanswers-4")
	private WebElement radio4;
	
	@FindBy (xpath = "//a[contains(text(),'Books')]")
	private WebElement books;
	
	@FindBy (xpath = "//a[contains(text(),'Computers')]")
	private WebElement computers;
	
	@FindBy (xpath = "//a[contains(text(),'Electronics')]")
	private WebElement electronics;
	
	@FindBy (xpath = "//a[contains(text(),'Apparel & Shoes')]")
	private WebElement shoes;
	
	@FindBy (xpath = "//a[contains(text(),'Digital downloads')]")
	private WebElement digital;
	
	@FindBy (xpath = "//a[contains(text(),'Jewelry')]")
	private WebElement jewelry;
	
	@FindBy (xpath = "//a[contains(text(),'Gift Cards')]")
	private WebElement gift;
	
	@FindBy (xpath = "(//input[@type='button'])[3]")
	private WebElement cart_button1;
	
	@FindBy (xpath = "(//input[@type='button'])[4]")
	private WebElement cart_button2;
	
	@FindBy (xpath = "(//input[@type='button'])[5]")
	private WebElement cart_button3;
	
	@FindBy (xpath = "(//input[@type='button'])[6]")
	private WebElement cart_button4;
	
	@FindBy (xpath = "(//input[@type='button'])[7]")
	private WebElement cart_button5;

	@FindBy (xpath = "(//input[@type='button'])[8]")
	private WebElement cart_button6;
	
	@FindBy (xpath = "//div[@class='header-logo']")
	private WebElement weblogo;
	
	public HomeModule (WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public WebElement register1() {
		return register;
	}
	public WebElement login() {
		return login;
	}
	public WebElement cart() {
		return cart;
	}
	public WebElement wishlist() {
		return wishlist;
	}
	public WebElement register() {
		return register;
	}
	public WebElement books() {
		return books;
	}
	public WebElement computers() {
		return computers;
	}
	public WebElement electronics() {
		return electronics;
	}
	public WebElement shoes() {
		return shoes;
	}
	public WebElement digital() {
		return digital;
	}
	public WebElement jewelry() {
		return jewelry;
	}
	public WebElement gift() {
		return gift;
	}
	public WebElement radio1() {
		return radio1;
	}
	public WebElement radio2() {
		return radio2;
	}
	public WebElement radio3() {
		return radio3;
	}
	public WebElement radio4() {
		return radio4;
	}
	public WebElement cart_button1() {
		return cart_button1;
	}
	public WebElement cart_button2() {
		return cart_button2;
	}
	public WebElement cart_button3() {
		return cart_button3;
	}
	public WebElement cart_button4() {
		return cart_button4;
	}
	public WebElement cart_button5() {
		return cart_button5;
	}
	public WebElement cart_button6() {
		return cart_button6;
	}
	public WebElement weblogo() {
		return weblogo;
	}
}
