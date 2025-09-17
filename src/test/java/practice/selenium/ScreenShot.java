package practice.selenium;

import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


public class ScreenShot {

	public static <File> void main(String[] args) throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.ilovepdf.com/");
		driver.manage().window().maximize();
		
		java.io.File source = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		java.io.File target = new java.io.File("C:\\Users\\visha\\Downloads\\xyz.jpg");
		FileUtils.copyFile(source, target);
				
		System.out.println("Screenshot taken succesfully");
				
			
		
	}

}
