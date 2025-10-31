package Day1;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class PgmDropDown {

	public static void main(String[] args) throws InterruptedException {
		//launch web browser
		WebDriver driver = new ChromeDriver();
		
		//Open URL
		driver.get("https://www.browserstack.com/guide/select-class-in-selenium");

		//Maximize window
		driver.manage().window().maximize();
		
		WebElement developers_dropdown = driver.findElement(By.xpath("//*[@id=\"developers-dd-toggle\"]"));
		Select objSelect= new Select(developers_dropdown);
		objSelect.selectByIndex(2);
		Thread.sleep(3000);
		
		
		
		
		
		

	}

}
