package Pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    //declaration
	//@FindBy(xpath = "//a[text()='Log in']")
	//private WebElement LoginButton;
	@FindBy(id = "Email")
	private WebElement EmailTextField;
	@FindBy(id = "Password")
	private WebElement PasswordTextField;
	@FindBy(xpath = "//input[@value='Log in']")
	private WebElement LoginButton;
	

	//initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	//getter


	public WebElement getEmailTextField() {
		return EmailTextField;
	}


	public WebElement getPasswordTextField() {
		return PasswordTextField;
	}


	public WebElement getLoginButton() {
		return LoginButton;
	}
	
}


