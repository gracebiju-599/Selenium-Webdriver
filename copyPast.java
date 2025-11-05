package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class copyPast {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webDriver.chrome.driver", "C:\\Users\\grace\\Desktop\\selenium drivers\\chromedriver-win32\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		WebElement first=driver.findElement(By.xpath("//*[@id=\"userName\"]"));
		first.click();
		first.sendKeys("Grace Biju");
		
		WebElement mail=driver.findElement(By.xpath("//*[@id=\"userEmail\"]"));
		mail.click();
		mail.sendKeys("gracebiju599@gmail.com");
		
		WebElement curradd=driver.findElement(By.xpath("//*[@id=\"currentAddress\"]"));
		curradd.click();
		curradd.sendKeys("Kavanamattathil");
		
		curradd.sendKeys(Keys.CONTROL + "a");
		Thread.sleep(2000);
		
		curradd.sendKeys(Keys.CONTROL + "c");
		Thread.sleep(2000);
		
		WebElement peradd=driver.findElement(By.xpath("//*[@id=\"permanentAddress\"]"));
		peradd.sendKeys(Keys.CONTROL + "v");
		Thread.sleep(2000);
		
		
		
		
		

	}

}
