package search_context_method;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Method_webelement {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		driver.manage().window().maximize();
		
//		WebElement un = driver.findElement(By.name("email"));
//		Thread.sleep(2000);
//		un.sendKeys("Anu");
//		Thread.sleep(1000);
//		un.clear();
//		un.sendKeys("Anusingh@gmail.com");
//		
//		WebElement Login = driver.findElement(By.name("login"));
//		if(Login.isDisplayed()&& Login.isEnabled()) {
//	//		Login.click();
//		}
//		
//		driver.findElement(By.linkText("Create new account")).click();
		WebElement femaleRadio = driver.findElement(By.xpath("//label[text()='Female']/input"));
		if(femaleRadio.isDisplayed()&& femaleRadio.isEnabled()) {
			System.out.println(femaleRadio.isSelected());
			femaleRadio.click();
			Thread.sleep(2000);
		}
		
		System.out.println(femaleRadio.isSelected());

		
		System.out.println(femaleRadio.getSize());
		System.out.println(femaleRadio.getLocation());
		//System.out.println(femaleRadio.getCssValue(null)s);
		System.out.println(femaleRadio.getRect().getDimension());
		System.out.println(femaleRadio.getRect().getHeight());
		System.out.println(femaleRadio.getRect().getWidth());
		System.out.println(femaleRadio.getRect().getPoint());
		System.out.println(femaleRadio.getRect().getX());
		System.out.println(femaleRadio.getRect().getY());
		driver.quit();
		
		
	
	}
		
}
