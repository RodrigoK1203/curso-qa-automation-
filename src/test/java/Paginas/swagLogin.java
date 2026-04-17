package Paginas;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
//import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class swagLogin {

	WebDriver driver;

	@BeforeClass
	public void setup() {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

	}

	@Test(priority  = 1)
	public void login() throws IOException {
		driver.get("https://www.saucedemo.com/");

		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();

		//Asercion: validar que esta en inventario
		Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));

		takeScreenshot("login_succes");


	}
	@Test(priority  = 2)
	public void agregarProductocarro() throws IOException {

		driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
		//Aserción: para validar que el carrito tiene un producto
		String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();
		Assert.assertEquals(cartCount, "1"); 

		takeScreenshot("product_added");
	}
	@Test(priority  = 3)
	public void procesoCompra() throws IOException {

		driver.findElement(By.className("shopping_cart_link")).click();
		driver.findElement(By.id("checkout")).click();

		driver.findElement(By.id("first-name")).sendKeys("Mario");
		driver.findElement(By.id("last-name")).sendKeys("Hidalgo");
		driver.findElement(By.id("postal-code")).sendKeys("123456");

		driver.findElement(By.id("continue")).click();

		//Aserción: validar que estamos en overview
		Assert.assertTrue(driver.getCurrentUrl().contains("checkout-step-two"));

		driver.findElement(By.id("finish")).click();
		//Aserción final
		Assert.assertTrue(driver.getPageSource().contains("Thank you for your order!"));

		takeScreenshot("checkout_info");
	}
	
	@AfterClass
	public void tearDown() {
		driver.quit();

	}
	//metodo reutilisable para scrrenshot
    
	public void takeScreenshot(String Evidencias) throws IOException {

		File screen = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE );
		File dest = new File("screenshots/" + Evidencias + ".png") ;
		FileUtils.copyFile(screen, dest);

	}



}


