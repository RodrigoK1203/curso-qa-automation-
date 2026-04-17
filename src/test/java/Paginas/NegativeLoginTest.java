package Paginas;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class NegativeLoginTest {
	
	WebDriver driver;

	@BeforeMethod
	public void setup1() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();
		
	}
	@Test	
	public void invalidLoginTest() {
		
		driver.get("https://www.saucedemo.com/");
		
		driver.findElement(By.id("user-name")).sendKeys("wrong_user");
		driver.findElement(By.id("password")).sendKeys("wrong_pass");
		driver.findElement(By.id("login-button")).click();
		
		String errorMsg = driver.findElement(By.cssSelector("[data-test='error']")).getText();
		
		Assert.assertTrue(errorMsg.contains("Username and password do not match"));
		
		
		
	}
	@AfterMethod
    public void tearDown() {
        driver.quit();

	}       
}
