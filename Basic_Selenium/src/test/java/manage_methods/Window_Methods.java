package manage_methods;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Methods {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
	
		Window win = driver.manage().window();
		Thread.sleep(1000);
		
		/*win.maximize();
		Thread.sleep(1000);
		
		win.minimize();
		Thread.sleep(1000);
		
		win.fullscreen();
		Thread.sleep(1000);
		
		driver.close();
		driver.quit();*/
		
		Dimension dim = win.getSize();
		System.out.println(dim);
		
		int w = dim.getWidth();
		int h = dim.getHeight();
		
		System.out.println("width is :" + w);
		System.out.println("Height is :" + h);
		
		Thread.sleep(3000);
		//driver.close();
		
		Dimension dim2 = new Dimension(1300, 900);
		win.setSize(dim2);
		
		Thread.sleep(3000);
		
		//driver.close();
		
		

		
		
		
	}

}
