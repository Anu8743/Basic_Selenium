package search_context_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class easemytrip_xpath {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.easemytrip.com/");
		driver.manage().window().maximize();

		Thread.sleep(3000);
		driver.findElement(By.id("ddate")).click();
		
		Thread.sleep(3000);
		driver.findElement(By.xpath("//div[text() = 'Sep 2025']/../..//li[text()='30']")).click();
			
		Thread.sleep(10000);
		driver.quit();
	}

}
