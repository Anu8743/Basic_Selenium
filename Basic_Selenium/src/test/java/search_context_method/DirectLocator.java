package search_context_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		/*By by = By.id("email");
		WebElement un = driver.findElement(by);
		un.sendKeys("12345667890");*/
		
		driver.findElement(By.partialLinkText("De")).click();
		Thread.sleep(3000);
		//driver.quit();
	}

}
