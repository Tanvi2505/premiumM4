package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginModule {
	@FindBy(className = "ico-login")
	private WebElement login_link;
	
	@FindBy (id = "Email")
	private WebElement username;
	
	@FindBy (id = "Password")
	private WebElement password;
	
	@FindBy (name = "RememberMe")
	private WebElement rememberMe;
	
	@FindBy (css = ".button-1.login-button")
	private WebElement login_button;
	
	public LoginModule(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement loginlink() {
		return login_link;
	}
	
	public WebElement username() {
		return username;
	}
	
	public WebElement password() {
		return password;
	}
	
	public WebElement rememberme() {
		return rememberMe;
	}
	
	public WebElement loginbutton() {
		return login_button;
	}	
}
