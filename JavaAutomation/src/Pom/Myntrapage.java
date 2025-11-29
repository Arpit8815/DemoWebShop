package Pom;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Myntrapage {
	@FindBy(xpath = "//input[contains(@placeholder,'Search for products')]")
	private WebElement SearchTextFeild;
	
	@FindBy(xpath = "//input[contains(@placeholder,'Search for products')]")
	private List<WebElement> suggestion;
	
	public Myntrapage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getSearchTextFeild() {
		return SearchTextFeild;
	}

	public List<WebElement> getSuggestion() {
		return suggestion;
	}
}
