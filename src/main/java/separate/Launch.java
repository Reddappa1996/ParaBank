package separate;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Launch {
	public void login() {
		WebDriver driver= new ChromeDriver();
		driver.get("https://parabank.parasoft.com/parabank/index.htm?");
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Reddy");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Ntreddy@1996");
		driver.findElement(By.xpath("//input[@value='Log In']")).click();
		driver.findElement(By.xpath("//a[normalize-space()='Open New Account']")).click();
		
	}

}
