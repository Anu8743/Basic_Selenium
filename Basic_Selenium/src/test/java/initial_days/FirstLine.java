package initial_days;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class FirstLine {

	public static void main(String[] args) {
		// OBJECT CREATION
		/*ChromeDriver driver1 = new ChromeDriver();
		EdgeDriver driver2 = new EdgeDriver();
		FirefoxDriver driver3 = new FirefoxDriver();*/
		
		//UPCASTING 
		/*RemoteWebDriver driver = new ChromeDriver();
		RemoteWebDriver driver2 = new EdgeDriver();
		RemoteWebDriver driver3 = new FirefoxDriver();*/
		
		//RUNTIME POLYMORPHISM
		/*WebDriver driver = new ChromeDriver();
				  //driver = new EdgeDriver();
				  driver = new FirefoxDriver();*/
		
		//WEBDRIVER METHOD
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		String titel = driver.getTitle();
		System.out.println(titel);
		
		String currentURL = driver.getCurrentUrl();
		System.out.println(currentURL);
		
		System.out.println(driver.getPageSource());
			
		
	}

}
