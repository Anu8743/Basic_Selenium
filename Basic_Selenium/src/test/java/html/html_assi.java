package html;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class html_assi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("file:///C:/ANU/java%20eclipse/A-12-selenium-superstar/src/test/java/html/A-12_basic.html");
		driver.manage().window().maximize();
		driver.findElement(By.cssSelector("input[type='text']")).sendKeys("Anu@736");
		driver.findElement(By.xpath("//input[@type='number']")).sendKeys("9876543219");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("ani@123");
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("ani@123");
		driver.findElement(By.xpath("//input[@type='radio'and @name='gender']")).sendKeys("female");
		driver.findElement(By.xpath("//label[text() = 'Female']")).click();
		
		//Thread.speed(10000);

	}

}
