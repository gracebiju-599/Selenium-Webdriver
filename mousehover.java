package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mousehover {

	 


	 

			public static void main(String[] args) throws InterruptedException {
				System.setProperty("webdriver.chrome.driver", "C:\\Users\\grace\\Desktop\\selenium drivers\\chromedriver-win32\\\\chromedriver.exe");
				WebDriver driver=new ChromeDriver();
				driver.get("https://demo.nopcommerce.com/");
				driver.manage().window().maximize();
				
				Actions act=new Actions(driver);
				Thread.sleep(2000);
				WebElement compLink=driver.findElement(By.linkText("Computers"));
				act.moveToElement(compLink).build().perform();
				Thread.sleep(1000);
				
				WebElement elecLink=driver.findElement(By.linkText("Electronics"));
				act.moveToElement(elecLink).build().perform();
				Thread.sleep(1000);
				
			}

		


}
