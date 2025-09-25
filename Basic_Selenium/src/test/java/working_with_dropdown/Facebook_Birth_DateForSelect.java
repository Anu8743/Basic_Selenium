package working_with_dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Facebook_Birth_DateForSelect {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		
		WebElement dayDD = driver.findElement(By.id("day"));
		Select selDay = new Select(dayDD);
		selDay.selectByIndex(23);
		
		WebElement monDD = driver.findElement(By.id("month"));
		Select selMon = new Select(monDD);
		selMon.selectByValue("8");
		
		WebElement yearDD = driver.findElement(By.id("year"));
		Select selYear = new Select(yearDD);
		selYear.selectByVisibleText("2002");
		
		Thread.sleep(12000);
		driver.quit();
		
	}

}
