package Day1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SecondTestCases {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		//Maximize the Window
		driver.manage().window().maximize();
		
		//driver.findElement(By.name("username")).sendKeys("Admin");
		
	//driver.findElement(By.className("oxd-input oxd-input--active")).sendKeys("Admin");

	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Perfumes");
	
	  boolean logoDisplaystatus  = driver.findElement(By.id("nav-logo-sprites")).isDisplayed();
	  System.out.println(logoDisplaystatus);
	  
	}

}
