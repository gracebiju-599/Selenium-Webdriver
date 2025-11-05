package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class alertPop {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "C:\\\\Users\\\\grace\\\\Desktop\\\\selenium drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		String url= "https://demoqa.com/alerts";
		driver.get(url);
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
//Alert Box
		WebElement clickme1=driver.findElement(By.xpath("//*[@id=\"alertButton\"]"));
		clickme1.click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		//confirm Pop-Up
		WebElement clickme3= driver.findElement(By.id("confirmButton"));
		clickme3.click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		
		//Prompt Box
		WebElement clickme4=driver.findElement(By.xpath("//*[@id=\"promtButton\"]"));
		clickme4.click();
		Thread.sleep(2000);
		driver.switchTo().alert().sendKeys("grace");
		driver.switchTo().alert().accept();
		

	}

}
