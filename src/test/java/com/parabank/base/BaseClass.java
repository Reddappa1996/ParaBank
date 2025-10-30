package com.parabank.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeTest;

import com.google.common.io.Files;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	public static Properties prop;
	public static WebDriver driver;
	@BeforeTest
	public void loadconfig() throws FileNotFoundException {
		
		prop=new Properties();
		FileInputStream file= new FileInputStream(System.getProperty("user.dir")+ "\\Configuration\\config.properties");
		try {
			prop.load(file);
			System.out.println("driver: " +driver);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
	}
	public static void launchApp() {
		
		WebDriverManager.chromedriver().setup();
		String browserName=prop.getProperty("browser");
		if(browserName.contains("chrome")) {
			driver=new ChromeDriver();
		}else if(browserName.contains("FireFox")) {
			driver=new FirefoxDriver();
			
		}else if(browserName.contains("IE")) {
			driver=new InternetExplorerDriver();
		}	
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.get(prop.getProperty("url"));
	}
	 public String captureScreen(String testName) throws IOException {
	        String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
	        String screenshotName = testName + "_" + timeStamp + ".png";
	        String screenshotPath = System.getProperty("user.dir") + File.separator + "screenshots" + File.separator + screenshotName;

	        File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        File destFile = new File(screenshotPath);
	        java.nio.file.Files.copy(srcFile.toPath(), destFile.toPath());

	        return screenshotPath;
	    }
	
}
