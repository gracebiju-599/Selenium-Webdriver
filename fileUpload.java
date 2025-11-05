package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class fileUpload {
	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\Users\\grace\\Desktop\\selenium drivers\\chromedriver-win32\\chromedriver.exe" );
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement choose=driver.findElement(By.xpath("//*[@id=\"file-upload\"]"));
		choose.sendKeys("C:\\Users\\grace\\Pictures\\Screenshots\\dev.jpg");
		Thread.sleep(2000);
		
		WebElement upload=driver.findElement(By.xpath("//*[@id=\"file-submit\"]"));
		upload.click();
		
		
	}

}
