package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Login {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\grace\\\\Desktop\\\\selenium drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
//		driver.findElement(By.id("user-name")).click();
//		driver.findElement(By.id("user-name")).sendKeys("standard_user");
//		Thread.sleep(2000);
		WebElement user=driver.findElement(By.id("user-name"));
		user.click();
		user.sendKeys("standard_user");
		
      //driver.findElement(By.xpath("//*[@id=\"password\"]")).click();
	  //driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		//Thread.sleep(2000);
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		pass.click();
		pass.sendKeys("secret_sauce");
		
		
		driver.findElement(By.name("login-button")).click();
		
		WebElement addcart=driver.findElement(By.xpath("//*[@id=\"item_4_title_link\"]/div"));
		addcart.click();
		WebElement cart=driver.findElement(By.id("add-to-cart"));
		cart.click();
		
		WebElement carticon=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
		carticon.click();
		
		WebElement check=driver.findElement(By.xpath("//*[@id=\"checkout\"]"));
		check.click();
		
		WebElement first=driver.findElement(By.id("first-name"));
		first.click();
		first.sendKeys("XYZ");
		WebElement second=driver.findElement(By.id("last-name"));
		second.click();
		second.sendKeys("fgh");
		WebElement code=driver.findElement(By.id("postal-code"));
		code.click();
		code.sendKeys("1234");
		
		WebElement conti=driver.findElement(By.id("continue"));
		conti.click();
		WebElement fin=driver.findElement(By.id("finish"));
		fin.click();
		
		
		


	}

}


