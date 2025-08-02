package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageObjects.LoginPageFactory;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class SauceDemologinstepDefination {
	public WebDriver driver;
	public LoginPageFactory login;
	
	@Given("User is in login page")
	public void user_is_in_login_page() {
		
	   driver=new ChromeDriver();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   driver.get("https://www.saucedemo.com/v1/");
	   driver.manage().window().maximize();
	  
	}
	
	@When("User enters {string} and {string}")
	public void user_enters_and(String username, String password) {
		login=new LoginPageFactory(driver);
	 login.enterUsername(username);
	 login.enterPassword(password);
	}
	@When("Clicks on Login Button")
	public void clicks_on_login_button() {
		login.clickLoginButton();
	
	}
	@Then("Close the browser")
	public void close_the_browser() {
	   driver.close();
	}
	
}
