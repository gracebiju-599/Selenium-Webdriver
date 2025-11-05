package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Chrome {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\grace\\\\Desktop\\\\selenium drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement search=driver.findElement(By.xpath("//*[@id=\"APjFqb\"]"));
		search.click();
		search.sendKeys("Camerin folks");
		WebElement sea=driver.findElement(By.xpath("/html/body"));
		sea.click();
		

	}

}
