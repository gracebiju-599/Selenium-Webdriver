package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class dragndrop {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\grace\\\\Desktop\\\\selenium drivers\\\\chromedriver-win32//chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		Actions act=new Actions(driver);
		driver.get("https://webdriveruniversity.com/Actions/index.html");
		
		WebElement from=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));
		WebElement to=driver.findElement(By.xpath("//*[@id=\"droppable\"]"));
		act.dragAndDrop(from, to).build().perform();
		
		WebElement doublecli=driver.findElement(By.xpath("//*[@id=\"double-click\"]"));
		act.doubleClick(doublecli).build().perform();
		

	}

}
