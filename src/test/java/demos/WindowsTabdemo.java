package demos;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;
 
public class WindowsTabdemo {
 
	@Test
	
	public void testWindows() throws InterruptedException {
	
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	
	driver.get("https://the-internet.herokuapp.com");
	String parent = driver.getWindowHandle();
	driver.switchTo().newWindow(WindowType.WINDOW);
	driver.get("https://the-internet.herokuapp.com/login");
	
	System.out.println("Now a tab title : "+ driver.getTitle());
	
	driver.switchTo().window(parent);
	System.out.println("back to parent tab title : "+ driver.getTitle());
	
	Thread.sleep(5000);
}}
 