package search_context_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class demowebshop_xpath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		By by =By.xpath("//label[text() = 'Poor']");
		WebElement poor = driver.findElement(by);
		poor.click();
		Thread.sleep(3000);
		
		driver.findElement(By.id("vote-poll-1")).click();
		Thread.sleep(10000);
		driver.quit();		
		
		
		
		
		
		Thread.sleep(10000);
		driver.quit();
	}

}
