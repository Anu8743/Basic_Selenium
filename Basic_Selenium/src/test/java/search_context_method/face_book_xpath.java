package search_context_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class face_book_xpath {

	public static void main(String[] args) throws InterruptedException {

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		

		driver.findElement(By.xpath("//input[contains(@name, 'firstname')]")).sendKeys("Anu");
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//input[contains(@name, 'lastname')]")).sendKeys("singh");
		Thread.sleep(3000);
		
		driver.findElement(By.id("day")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//option[@value = '25']")).click();
		
		driver.findElement(By.id("month")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//option[@value = '8']")).click();
		Thread.sleep(3000);
		
		//driver.findElement(By.xpath("//option[@value = '2000']")).click();
		
		driver.findElement(By.xpath("//option[@value = '2000']")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.xpath("//label[text() = 'Female']")).click();
		Thread.sleep(10000);
		driver.quit();		
		
		Thread.sleep(10000);
		driver.quit();
	}

}
