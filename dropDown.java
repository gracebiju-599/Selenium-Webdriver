package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;





public class dropDown {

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
		driver.findElement(By.xpath("//*[@id=\"login-button\"]")).click();
		//driver.navigate().back();
		//driver.navigate().forward();
		WebElement list=driver.findElement(By.xpath("//*[@id=\"header_container\"]/div[2]/div/span/select"));
		Thread.sleep(2000);
		Select obj=new Select(list);
		//obj.selectByIndex(2);
		obj.selectByValue("za");
		//obj.selectByVisibleText("Name (A to Z)");
		
		

	}

}
