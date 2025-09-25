package working_with_dropdown;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Bolly {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("");
		
		WebElement characterDD = driver.findElement(By.id("kalakar"));
		Select selChar = new Select(characterDD);
		
//		selChar.selectByIndex(5);
//		selChar.selectByIndex(11);
		
		List<WebElement> chars = selChar.getOptions();
		System.out.println(chars.size());
		
		for(int i =0;i<chars.size();i++) {
			selChar.selectByIndex(i);
			Thread.sleep(500);
		}
		
		List<WebElement> selected = selChar.getAllSelectedOptions();
		for(WebElement i:selected) {
			System.out.println(i.getText());
		}
		
		Thread.sleep(3000);
		driver.quit();
		
		
		
		

	}

}
