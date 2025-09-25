package working_with_action;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Slider {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.switchTo().frame(0);
		
		WebElement slider = driver.findElement(By.id("slider"));
		Actions act = new Actions(driver);
		//Thread.sleep(500);
		
		act.moveToElement(slider,0,0).click().build().perform();
		Thread.sleep(200);
		act.moveToElement(slider, 10, 0).click().build().perform();
		Thread.sleep(200);
		act.moveToElement(slider, 20, 0).click().build().perform();
		Thread.sleep(200);
		act.moveToElement(slider, 30, 0).click().build().perform();
		Thread.sleep(200);
		act.moveToElement(slider, 40, 0).click().build().perform();
		Thread.sleep(200);
		act.moveToElement(slider, 50, 0).click().build().perform();
		Thread.sleep(200);
		driver.quit();	
		
	}

}
