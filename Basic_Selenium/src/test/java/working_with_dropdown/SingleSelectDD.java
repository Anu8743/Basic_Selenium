package working_with_dropdown;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SingleSelectDD {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("");
		
		WebElement StudentsDD = driver.findElement(By.id("student"));
		
		Select selStud = new Select(StudentsDD);
		selStud.selectByIndex(0);
		Thread.sleep(1000);
		selStud.selectByValue("1");
		Thread.sleep(1000);
		selStud.selectByIndex(3);
		Thread.sleep(1000);
		driver.quit();
		
	}

}
