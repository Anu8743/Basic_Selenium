package search_context_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Xpath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		
		/*driver.findElement(By.id("email")).sendKeys("anu@gmail.com");
		driver.findElement(By.name("password")).sendKeys("anu@#323");
		driver.findElement(By.name("login")).click();*/
		
		driver.manage().window().maximize();
    	driver.findElement(By.cssSelector("input[type='text']")).sendKeys("9872753523");
		driver.findElement(By.xpath("//input[@data-testid='royal-pass']")).sendKeys("ashd@323bajs");
		driver.findElement(By.xpath("//button[@data-testid='royal-login-button']")).click();
		
		Thread.sleep(10000);
		driver.quit();
	}

}
