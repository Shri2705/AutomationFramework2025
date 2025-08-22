package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import jdk.internal.org.jline.utils.Log;

public class LoginPage {
	private WebDriver driver;
	private By usernameTextBox = By.id("Email");
	private By passwordTextBox = By.id("password");
	private By loginButton = By
			.xpath("/html[1]/body[1]/div[6]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[1]/form[1]/div[3]/button[1]");

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterUsername(String username) {
		driver.findElement(usernameTextBox).sendKeys(username);

	}

	public void enterPassword(String password) {
		driver.findElement(usernameTextBox).sendKeys(password);

	}
	
public void clickLogin() {
	Log.info("Clicking logging button..");
	driver.findElement(loginButton).click();
	}
}
